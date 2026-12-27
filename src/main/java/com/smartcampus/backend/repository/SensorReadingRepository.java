package com.smartcampus.backend.repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    // Calculate average sensor values for a room
    @Query("""
        SELECT AVG(s.temperature),
               AVG(s.humidity),
               AVG(s.noiseRms),
               AVG(s.lightRaw),
               COUNT(s.id)
        FROM SensorReading s
        WHERE s.roomId = :roomId
        AND s.mock = :mock
        AND s.recordedAt BETWEEN :startTime AND :endTime
        """)
    List<Object[]> getRoomAverages(
            @Param("roomId") Long roomId,
            @Param("mock") boolean mock,
            @Param("startTime") OffsetDateTime startTime,
            @Param("endTime") OffsetDateTime endTime);
}