package com.smartcampus.backend.entity;

import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sensor_readings")
public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_id")
    private Long roomId;

    private Double temperature;

    private Double humidity;

    @Column(name = "noise_rms")
    private Double noiseRms;

    @Column(name = "light_raw")
    private Double lightRaw;

    @Column(name = "recorded_at")
    private OffsetDateTime recordedAt;

    @Column(name = "received_at",
            insertable = false, updatable = false)
    private OffsetDateTime receivedAt;

    @Column(name = "is_mock")
    private boolean mock = false;

    public SensorReading() {
    }

    public Long getId() {
        return id;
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

    public OffsetDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(OffsetDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public OffsetDateTime getReceivedAt() {
        return receivedAt;
    }

    public boolean isMock() {
        return mock;
    }

    public void setMock(boolean mock) {
        this.mock = mock;
    }
}