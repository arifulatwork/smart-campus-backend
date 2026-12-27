package com.smartcampus.backend.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
}