package com.smartcampus.backend.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class SensorReadingRequest {

    @NotNull
    @Positive
    private Long roomId;

    private Double temperature;

    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private Double humidity;

    @PositiveOrZero
    private Double noiseRms;

    @PositiveOrZero
    private Double lightRaw;

    @NotNull
    private OffsetDateTime timestamp;

    private boolean mock = false;

    public SensorReadingRequest() {
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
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