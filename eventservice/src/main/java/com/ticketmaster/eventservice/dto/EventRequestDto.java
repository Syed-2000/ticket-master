package com.ticketmaster.eventservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public class EventRequestDto {
    public String name;
    public LocalDateTime dateTime;
    public String type;
    public Integer venueId;
    public List<Integer> performerIds;
    private List<PerformerCreateDto> performers;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getVenueId() {
        return venueId;
    }

    public void setVenueId(Integer venueId) {
        this.venueId = venueId;
    }

    public List<Integer> getPerformerIds() {
        return performerIds;
    }

    public void setPerformerIds(List<Integer> performerIds) {
        this.performerIds = performerIds;
    }

    public List<PerformerCreateDto> getPerformers() {
        return performers;
    }

    public void setPerformers(List<PerformerCreateDto> performers) {
        this.performers = performers;
    }
}
