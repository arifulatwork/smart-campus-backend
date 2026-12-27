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

    public SensorReadingResponse saveReading(
            SensorReadingRequest request) {

        // Check if the room exists
        Room room = roomRepository.findById(request.getRoomId())
                .orElse(null);

        if (room == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Room not found");
        }

        // Check if the room is active
        if (!room.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Room is inactive");
        }

        // Create a new sensor reading
        SensorReading reading = new SensorReading();

        reading.setRoomId(request.getRoomId());
        reading.setTemperature(request.getTemperature());
        reading.setHumidity(request.getHumidity());
        reading.setNoiseRms(request.getNoiseRms());
        reading.setLightRaw(request.getLightRaw());
        reading.setRecordedAt(request.getTimestamp());
        reading.setMock(request.isMock());

        // Save the reading in the database
        SensorReading savedReading =
                sensorReadingRepository.save(reading);

        // Create the response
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
}