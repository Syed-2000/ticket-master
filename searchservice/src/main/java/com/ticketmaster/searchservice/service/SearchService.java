package com.ticketmaster.searchservice.service;

import com.ticketmaster.searchservice.dto.EventDTO;

import java.time.LocalDate;
import java.util.List;

public interface SearchService {
    List<EventDTO> search(String keyword, LocalDate startDate, LocalDate endDate, Integer pageSize, Integer page);
}
