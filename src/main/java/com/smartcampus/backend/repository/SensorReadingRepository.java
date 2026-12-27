package com.smartcampus.backend.repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.backend.entity.SensorReading;

public interface SensorReadingRepository
        extends JpaRepository<SensorReading, Long> {

    // Get the latest reading of a room
    Optional<SensorReading>
        findFirstByRoomIdAndMockOrderByRecordedAtDescIdDesc(
            Long roomId, boolean mock);

    // Get sensor readings within a time period
    List<SensorReading>
        findByRoomIdAndMockAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
            Long roomId,
            boolean mock,
            OffsetDateTime startTime,
            OffsetDateTime endTime,
            Pageable pageable);
}