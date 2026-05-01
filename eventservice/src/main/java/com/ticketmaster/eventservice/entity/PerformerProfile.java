package com.ticketmaster.eventservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "performer_profile")
public class PerformerProfile {
    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String portfolio; // work profile links JSON {platform:link}
    private String description;
    @ManyToOne
    @JoinColumn(name = "performer_id")
    private Performer performer;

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

    public String getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(String portfolio) {
        this.portfolio = portfolio;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Performer getPerformer() {
        return performer;
    }

    public void setPerformer(Performer performer) {
        this.performer = performer;
    }


}
