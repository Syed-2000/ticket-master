package com.ticketmaster.eventservice.dto;

public class PerformerProfileCreateDto {

    private String name;
    private String portfolio;
    private String description;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPortfolio() { return portfolio; }
    public void setPortfolio(String portfolio) { this.portfolio = portfolio; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}