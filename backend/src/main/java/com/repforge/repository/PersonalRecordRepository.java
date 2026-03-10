package com.repforge.repository;

import com.repforge.model.PersonalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PersonalRecordRepository extends JpaRepository<PersonalRecord, Long> {
    List<PersonalRecord> findByUserId(Long userId);

    List<PersonalRecord> findByUserIdAndExerciseId(Long userId, Long exerciseId);

    Optional<PersonalRecord> findByUserIdAndExerciseIdAndPrType(Long userId, Long exerciseId, String prType);

    List<PersonalRecord> findByUserIdAndDateAfter(Long userId, LocalDate date);
}
