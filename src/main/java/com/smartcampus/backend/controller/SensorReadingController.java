package com.smartcampus.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.smartcampus.backend.dto.RoomComparisonResponse;
import com.smartcampus.backend.dto.SensorReadingRequest;
import com.smartcampus.backend.dto.SensorReadingResponse;
import com.smartcampus.backend.service.SensorReadingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sensor-readings")
public class SensorReadingController {

    private final SensorReadingService sensorReadingService;

    public SensorReadingController(
            SensorReadingService sensorReadingService) {

        this.sensorReadingService = sensorReadingService;
    }

    // Save sensor data
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorReadingResponse addReading(
            @Valid @RequestBody SensorReadingRequest request) {

        return sensorReadingService.saveReading(request);
    }

    // Get the latest sensor reading
    @GetMapping("/latest/{roomId}")
    public SensorReadingResponse getLatestReading(
            @PathVariable("roomId") Long roomId,
            @RequestParam(name = "mock", defaultValue = "false")
            boolean mock) {

        return sensorReadingService.getLatestReading(roomId, mock);
    }

    // Get sensor reading history
    @GetMapping("/history/{roomId}")
    public List<SensorReadingResponse> getHistory(
            @PathVariable("roomId") Long roomId,
            @RequestParam(name = "hours", defaultValue = "24")
            int hours,
            @RequestParam(name = "mock", defaultValue = "false")
            boolean mock) {

        return sensorReadingService.getHistory(roomId, hours, mock);
    }

    // Compare average sensor values of rooms
    @GetMapping("/comparison")
    public List<RoomComparisonResponse> getRoomComparison(
            @RequestParam(name = "hours", defaultValue = "24")
            int hours,
            @RequestParam(name = "mock", defaultValue = "false")
            boolean mock) {

        return sensorReadingService.getRoomComparison(hours, mock);
    }
}