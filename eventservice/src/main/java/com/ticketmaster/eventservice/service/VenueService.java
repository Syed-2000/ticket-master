package com.ticketmaster.eventservice.service;

import com.ticketmaster.eventservice.dto.VenueDto;
import com.ticketmaster.eventservice.dto.VenueRequestDto;

import java.util.List;

public interface VenueService {
    VenueDto create(VenueRequestDto dto);

    VenueDto get(Integer id);

    List<VenueDto> getAll();

    VenueDto update(Integer id, VenueRequestDto dto);

    void delete(Integer id);
}
