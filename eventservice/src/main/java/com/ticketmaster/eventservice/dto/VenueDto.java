package com.ticketmaster.eventservice.dto;

import java.util.Map;

public class VenueDto {
    private Integer id;
    private String address;
    private Integer capacity;
    private Map<String, Object> seatMap; // JSON as object

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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
