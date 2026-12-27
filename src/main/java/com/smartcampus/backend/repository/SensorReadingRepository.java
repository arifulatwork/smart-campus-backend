package com.smartcampus.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.backend.entity.SensorReading;

public interface SensorReadingRepository
        extends JpaRepository<SensorReading, Long> {

    Optional<SensorReading>
        findFirstByRoomIdAndMockOrderByRecordedAtDescIdDesc(
            Long roomId, boolean mock);
}