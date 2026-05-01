package com.ticketmaster.eventservice.controller;

import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.service.PerformerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/performers")
public class PerformerController {
    private final PerformerService service;

    public PerformerController(PerformerService service) {
        this.service = service;
    }

    @PostMapping
    public PerformerDto create(@RequestBody PerformerRequestDto d) {
        return service.create(d);
    }

    @GetMapping("/{id}")
    public PerformerDto get(@PathVariable Integer id) {
        return service.get(id);
    }

    @GetMapping
    public List<PerformerDto> all() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public PerformerDto update(@PathVariable Integer id, @RequestBody PerformerRequestDto d) {
        return service.update(id, d);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
