package com.smartcampus.backend.dto;

public class RoomComparisonResponse {

    private Long roomId;
    private String roomName;
    private Double averageTemperature;
    private Double averageHumidity;
    private Double averageNoiseRms;
    private Double averageLightRaw;
    private long readingCount;
    private int hours;
    private boolean mock;

    public RoomComparisonResponse() {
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

    public Double getAverageTemperature() {
        return averageTemperature;
    }

    public void setAverageTemperature(Double averageTemperature) {
        this.averageTemperature = averageTemperature;
    }

    public Double getAverageHumidity() {
        return averageHumidity;
    }

    public void setAverageHumidity(Double averageHumidity) {
        this.averageHumidity = averageHumidity;
    }

    public Double getAverageNoiseRms() {
        return averageNoiseRms;
    }

    public void setAverageNoiseRms(Double averageNoiseRms) {
        this.averageNoiseRms = averageNoiseRms;
    }

    public Double getAverageLightRaw() {
        return averageLightRaw;
    }

    public void setAverageLightRaw(Double averageLightRaw) {
        this.averageLightRaw = averageLightRaw;
    }

    public long getReadingCount() {
        return readingCount;
    }

    public void setReadingCount(long readingCount) {
        this.readingCount = readingCount;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public boolean isMock() {
        return mock;
    }

    public void setMock(boolean mock) {
        this.mock = mock;
    }
}