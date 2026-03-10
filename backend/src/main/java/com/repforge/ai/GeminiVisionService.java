package com.repforge.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.repforge.dto.NutritionDto;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class GeminiVisionService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final OkHttpClient httpClient;
    private final ObjectMapper objectMapper;

    private static final String FOOD_ANALYSIS_PROMPT = """
            Analyze this food image carefully. Identify the food item(s) and estimate the nutritional information.

            You MUST respond ONLY with a valid JSON object in this exact format, with no other text:
            {"food":"<food name>","calories":<number>,"protein":<grams as number>,"carbs":<grams as number>,"fat":<grams as number>,"serving":"<estimated serving size>"}

            Rules:
            - calories, protein, carbs, fat must be numbers (not strings)
            - serving should describe the estimated portion shown
            - If you recognize Indian food, use the Indian name (e.g., "Paneer Butter Masala" not "Indian cheese curry")
            - Be as accurate as possible with nutritional estimates
            - Respond with ONLY the JSON, no markdown, no explanation
            """;

    public GeminiVisionService() {
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public NutritionDto.FoodAnalysisResponse analyzeImage(byte[] imageBytes, String mimeType) {
        try {
            String base64Image = Base64.getEncoder().encodeToString(imageBytes);
            String requestBody = buildVisionRequestBody(base64Image, mimeType);

            String url = apiUrl + "?key=" + apiKey;
            Request request = new Request.Builder()
                    .url(url)
                    .post(RequestBody.create(requestBody, MediaType.parse("application/json")))
                    .addHeader("Content-Type", "application/json")
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    log.error("Gemini Vision API error: {}", response.code());
                    return NutritionDto.FoodAnalysisResponse.builder()
                            .success(false)
                            .message("AI service is currently unavailable. Please try again later.")
                            .build();
                }

                String responseBody = response.body().string();
                return parseAnalysisResponse(responseBody);
            }

        } catch (Exception e) {
            log.error("Error calling Gemini Vision API", e);
            return NutritionDto.FoodAnalysisResponse.builder()
                    .success(false)
                    .message("Error analyzing image: " + e.getMessage())
                    .build();
        }
    }

    private String buildVisionRequestBody(String base64Image, String mimeType) {
        return String.format("""
                {
                    "contents": [{
                        "parts": [
                            {
                                "text": "%s"
                            },
                            {
                                "inlineData": {
                                    "mimeType": "%s",
                                    "data": "%s"
                                }
                            }
                        ]
                    }],
                    "generationConfig": {
                        "temperature": 0.2,
                        "topK": 40,
                        "topP": 0.95,
                        "maxOutputTokens": 200
                    }
                }
                """, escapeJson(FOOD_ANALYSIS_PROMPT), mimeType, base64Image);
    }

    private NutritionDto.FoodAnalysisResponse parseAnalysisResponse(String responseBody) {
        try {
            JsonNode root = objectMapper.readTree(responseBody);
            JsonNode candidates = root.path("candidates");

            if (candidates.isArray() && candidates.size() > 0) {
                String text = candidates.get(0).path("content").path("parts").get(0).path("text").asText();

                // Clean up response — remove markdown code fences if AI wraps in them
                text = text.replaceAll("```json\\s*", "").replaceAll("```\\s*", "").trim();

                JsonNode foodData = objectMapper.readTree(text);
                return NutritionDto.FoodAnalysisResponse.builder()
                        .food(foodData.path("food").asText())
                        .calories(foodData.path("calories").asDouble())
                        .protein(foodData.path("protein").asDouble())
                        .carbs(foodData.path("carbs").asDouble())
                        .fat(foodData.path("fat").asDouble())
                        .serving(foodData.path("serving").asText())
                        .success(true)
                        .message("Food analyzed successfully")
                        .build();
            }

            return NutritionDto.FoodAnalysisResponse.builder()
                    .success(false).message("Could not analyze image").build();
        } catch (Exception e) {
            log.error("Error parsing Gemini response", e);
            return NutritionDto.FoodAnalysisResponse.builder()
                    .success(false).message("Error parsing AI response").build();
        }
    }

    private String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
