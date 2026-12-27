package com.smartcampus.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.backend.entity.SensorReading;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {

}