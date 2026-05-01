package com.ticketmaster.eventservice.dto;

import java.util.Map;

public class VenueRequestDto {
    public String address;
    public Integer capacity;
    private Map<String, Object> seatMap;


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Map<String, Object> getSeatMap() {
        return seatMap;
    }

    public void setSeatMap(Map<String, Object> seatMap) {
        this.seatMap = seatMap;
    }
}