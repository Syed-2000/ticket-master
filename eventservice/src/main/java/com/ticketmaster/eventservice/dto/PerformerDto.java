package com.ticketmaster.eventservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public class PerformerDto {
    private Integer id;
    private String type;
    private LocalDateTime time;

    private List<PerformerProfileDto> profiles;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public List<PerformerProfileDto> getProfiles() {
        return profiles;
    }

    public void setProfiles(List<PerformerProfileDto> profiles) {
        this.profiles = profiles;
    }
}
