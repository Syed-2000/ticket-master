package com.ticketmaster.eventservice.service;

import com.ticketmaster.eventservice.dto.PerformerProfileDto;
import com.ticketmaster.eventservice.dto.PerformerProfileRequestDto;

import java.util.List;

public interface PerformerProfileService {

    PerformerProfileDto create(PerformerProfileRequestDto d);

    List<PerformerProfileDto> getAll();

    void delete(Integer id);
}
