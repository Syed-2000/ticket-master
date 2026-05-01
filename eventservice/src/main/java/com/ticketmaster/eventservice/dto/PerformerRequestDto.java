package com.ticketmaster.eventservice.dto;

import java.time.LocalDateTime;

public class PerformerRequestDto {
    public String type;
    public LocalDateTime time;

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
}