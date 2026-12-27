package com.smartcampus.backend.dto;

import java.time.OffsetDateTime;

public class SensorReadingResponse {

    private Long id;
    private Long roomId;
    private String roomName;
    private Double temperature;
    private Double humidity;
    private Double noiseRms;
    private Double lightRaw;
    private OffsetDateTime timestamp;
    private boolean mock;

    public SensorReadingResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Double getNoiseRms() {
        return noiseRms;
    }

    public void setNoiseRms(Double noiseRms) {
        this.noiseRms = noiseRms;
    }

    public Double getLightRaw() {
        return lightRaw;
    }

    public void setLightRaw(Double lightRaw) {
        this.lightRaw = lightRaw;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(OffsetDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isMock() {
        return mock;
    }

    public void setMock(boolean mock) {
        this.mock = mock;
    }
}