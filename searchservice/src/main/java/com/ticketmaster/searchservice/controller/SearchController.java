package com.ticketmaster.searchservice.controller;

import com.ticketmaster.searchservice.dto.EventDTO;
import com.ticketmaster.searchservice.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/events/search")
public class SearchController {


    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public List<EventDTO> search(
            @RequestParam(name = "keywork") String keyword,
            @RequestParam(name = "start") LocalDate startDate,
            @RequestParam(name = "end") LocalDate endDate,
            @RequestParam(name = "pageSize") Integer pageSize,
            @RequestParam(name = "page") Integer page
            ){
        return searchService.search(keyword, startDate, endDate, pageSize, page);

    }



}
