package com.smartcampus.backend.service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.smartcampus.backend.dto.RoomComparisonResponse;
import com.smartcampus.backend.dto.SensorReadingRequest;
import com.smartcampus.backend.dto.SensorReadingResponse;
import com.smartcampus.backend.entity.Room;
import com.smartcampus.backend.entity.SensorReading;
import com.smartcampus.backend.repository.RoomRepository;
import com.smartcampus.backend.repository.SensorReadingRepository;

@Service
public class SensorReadingService {

    private final RoomRepository roomRepository;
    private final SensorReadingRepository sensorReadingRepository;

    public SensorReadingService(
            RoomRepository roomRepository,
            SensorReadingRepository sensorReadingRepository) {

        this.roomRepository = roomRepository;
        this.sensorReadingRepository = sensorReadingRepository;
    }

    // Save sensor data
    public SensorReadingResponse saveReading(
            SensorReadingRequest request) {

        Room room = roomRepository.findById(request.getRoomId())
                .orElse(null);

        if (room == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Room not found");
        }

        if (!room.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Room is inactive");
        }

        SensorReading reading = new SensorReading();

        reading.setRoomId(request.getRoomId());
        reading.setTemperature(request.getTemperature());
        reading.setHumidity(request.getHumidity());
        reading.setNoiseRms(request.getNoiseRms());
        reading.setLightRaw(request.getLightRaw());
        reading.setRecordedAt(request.getTimestamp());
        reading.setMock(request.isMock());

        SensorReading savedReading =
                sensorReadingRepository.save(reading);

        SensorReadingResponse response =
                new SensorReadingResponse();

        response.setId(savedReading.getId());
        response.setRoomId(savedReading.getRoomId());
        response.setRoomName(room.getName());
        response.setTemperature(savedReading.getTemperature());
        response.setHumidity(savedReading.getHumidity());
        response.setNoiseRms(savedReading.getNoiseRms());
        response.setLightRaw(savedReading.getLightRaw());
        response.setTimestamp(savedReading.getRecordedAt());
        response.setMock(savedReading.isMock());

        return response;
    }

    // Get the latest sensor reading
    public SensorReadingResponse getLatestReading(
            Long roomId, boolean mock) {

        Room room = roomRepository.findById(roomId)
                .orElse(null);

        if (room == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Room not found");
        }

        SensorReading reading = sensorReadingRepository
                .findFirstByRoomIdAndMockOrderByRecordedAtDescIdDesc(
                        roomId, mock)
                .orElse(null);

        if (reading == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No sensor reading found");
        }

        SensorReadingResponse response =
                new SensorReadingResponse();

        response.setId(reading.getId());
        response.setRoomId(reading.getRoomId());
        response.setRoomName(room.getName());
        response.setTemperature(reading.getTemperature());
        response.setHumidity(reading.getHumidity());
        response.setNoiseRms(reading.getNoiseRms());
        response.setLightRaw(reading.getLightRaw());
        response.setTimestamp(reading.getRecordedAt());
        response.setMock(reading.isMock());

        return response;
    }

    // Get sensor reading history
    public List<SensorReadingResponse> getHistory(
            Long roomId, int hours, boolean mock) {

        // Check if the room exists
        Room room = roomRepository.findById(roomId)
                .orElse(null);

        if (room == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Room not found");
        }

        // Check the time period
        if (hours < 1 || hours > 168) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid time period");
        }

        // Calculate the time range
        OffsetDateTime endTime = OffsetDateTime.now();
        OffsetDateTime startTime = endTime.minusHours(hours);

        // Get readings from the database
        List<SensorReading> readings = sensorReadingRepository
                .findByRoomIdAndMockAndRecordedAtBetweenOrderByRecordedAtDescIdDesc(
                        roomId,
                        mock,
                        startTime,
                        endTime,
                        PageRequest.of(0, 1000));

        List<SensorReadingResponse> responses = new ArrayList<>();

        // Convert readings into responses
        for (SensorReading reading : readings) {

            SensorReadingResponse response =
                    new SensorReadingResponse();

            response.setId(reading.getId());
            response.setRoomId(reading.getRoomId());
            response.setRoomName(room.getName());
            response.setTemperature(reading.getTemperature());
            response.setHumidity(reading.getHumidity());
            response.setNoiseRms(reading.getNoiseRms());
            response.setLightRaw(reading.getLightRaw());
            response.setTimestamp(reading.getRecordedAt());
            response.setMock(reading.isMock());

            responses.add(response);
        }

        return responses;
    }

    // Compare average sensor values of rooms
    public List<RoomComparisonResponse> getRoomComparison(
            int hours, boolean mock) {

        // Check the time period
        if (hours < 1 || hours > 168) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid time period");
        }

        // Calculate the time range
        OffsetDateTime endTime = OffsetDateTime.now();
        OffsetDateTime startTime = endTime.minusHours(hours);

        // Get all rooms
        List<Room> rooms = roomRepository.findAll();

        List<RoomComparisonResponse> responses = new ArrayList<>();

        for (Room room : rooms) {

            // Skip inactive rooms
            if (!room.isActive()) {
                continue;
            }

            // Get average values for the room
            List<Object[]> results =
                    sensorReadingRepository.getRoomAverages(
                            room.getId(),
                            mock,
                            startTime,
                            endTime);

            RoomComparisonResponse response =
                    new RoomComparisonResponse();

            response.setRoomId(room.getId());
            response.setRoomName(room.getName());
            response.setHours(hours);
            response.setMock(mock);

            if (!results.isEmpty()) {

                Object[] values = results.get(0);

                response.setAverageTemperature((Double) values[0]);
                response.setAverageHumidity((Double) values[1]);
                response.setAverageNoiseRms((Double) values[2]);
                response.setAverageLightRaw((Double) values[3]);
                response.setReadingCount((Long) values[4]);
            }

            responses.add(response);
        }

        return responses;
    }
}