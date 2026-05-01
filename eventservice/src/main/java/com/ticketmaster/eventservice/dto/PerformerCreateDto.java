package com.ticketmaster.eventservice.dto;


import java.time.LocalDateTime;
import java.util.List;

public class PerformerCreateDto {

    private String type;
    private LocalDateTime time;

    private List<PerformerProfileCreateDto> profiles;

    // getters/setters

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDateTime getTime() { return time; }
    public void setTime(LocalDateTime time) { this.time = time; }

    public List<PerformerProfileCreateDto> getProfiles() { return profiles; }
    public void setProfiles(List<PerformerProfileCreateDto> profiles) { this.profiles = profiles; }
}