package com.ticketmaster.eventservice.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "performer")
public class Performer {
    @Id
    @GeneratedValue
    private Integer id;
    private String type; // individual or group
    private LocalDateTime time; // performing time
    @OneToMany(mappedBy = "performer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PerformerProfile> performerProfile;
    @ManyToMany(mappedBy = "performers")
    private List<Event> event = new ArrayList<>();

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

    public List<PerformerProfile> getPerformerProfile() {
        return performerProfile;
    }

    public void setPerformerProfile(List<PerformerProfile> performerProfile) {
        this.performerProfile = performerProfile;
    }

    public List<Event> getEvent() {
        return event;
    }

    public void setEvent(List<Event> event) {
        this.event = event;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Performer performer = (Performer) o;
        // ONLY compare the ID
        return id != null && id.equals(performer.id);
    }

    @Override
    public int hashCode() {
        // Standard JPA practice: return a constant or the class hash
        // This ensures the object stays in the same Set bucket after getting an ID
        return getClass().hashCode();
    }
}
