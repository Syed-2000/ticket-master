package com.ticketmaster.searchservice.service.impl;

import com.ticketmaster.searchservice.dto.EventDTO;
import com.ticketmaster.searchservice.service.SearchService;

import java.time.LocalDate;
import java.util.List;

public class SearchServiceImpl implements SearchService {
    @Override
    public List<EventDTO> search(String keyword, LocalDate startDate, LocalDate endDate, Integer pageSize, Integer page) {
        return List.of();
    }
}
