package com.ticketmaster.eventservice.controller;

import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.service.VenueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venues")
public class VenueController {

    private final VenueService service;

    public VenueController(VenueService service) {
        this.service = service;
    }

    @PostMapping
    public VenueDto create(@RequestBody VenueRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public VenueDto get(@PathVariable Integer id) {
        return service.get(id);
    }

    @GetMapping
    public List<VenueDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public VenueDto update(@PathVariable Integer id,
                           @RequestBody VenueRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
