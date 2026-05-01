package com.ticketmaster.eventservice.service;

import com.ticketmaster.eventservice.dto.EventRequestDto;
import com.ticketmaster.eventservice.dto.EventResponseDto;

import java.util.List;

public interface EventService {
    EventResponseDto create(EventRequestDto dto);

    EventResponseDto get(Integer id);

    List<EventResponseDto> getAll();

    EventResponseDto update(Integer id, EventRequestDto dto);

    void delete(Integer id);

    void addPerformer(Integer eventId, Integer performerId);
}
