package com.repforge.repository;

import com.repforge.model.BodyMeasurement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BodyMeasurementRepository extends JpaRepository<BodyMeasurement, Long> {
    List<BodyMeasurement> findByUserIdOrderByDateDesc(Long userId);
}
