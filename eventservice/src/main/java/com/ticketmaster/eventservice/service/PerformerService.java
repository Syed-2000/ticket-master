package com.ticketmaster.eventservice.service;

import com.ticketmaster.eventservice.dto.PerformerDto;
import com.ticketmaster.eventservice.dto.PerformerRequestDto;

import java.util.List;

public interface PerformerService {
    PerformerDto create(PerformerRequestDto d);

    PerformerDto get(Integer id);

    List<PerformerDto> getAll();

    PerformerDto update(Integer id, PerformerRequestDto d);

    void delete(Integer id);
}
