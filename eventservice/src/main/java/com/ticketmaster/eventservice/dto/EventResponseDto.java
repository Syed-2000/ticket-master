package com.ticketmaster.eventservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public class EventResponseDto {
    private Integer id;
    private String name;
    private LocalDateTime dateTime;
    private String type;

    private VenueDto venue;
    private List<PerformerDto> performers;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public VenueDto getVenue() {
        return venue;
    }

    public void setVenue(VenueDto venue) {
        this.venue = venue;
    }

    public List<PerformerDto> getPerformers() {
        return performers;
    }

    public void setPerformers(List<PerformerDto> performers) {
        this.performers = performers;
    }
}