package com.smartcampus.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.backend.entity.Device;

public interface DeviceRepository extends JpaRepository<Device, Long> {

}