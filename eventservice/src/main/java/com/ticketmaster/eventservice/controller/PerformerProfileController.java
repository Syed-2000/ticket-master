package com.ticketmaster.eventservice.controller;
import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.service.PerformerProfileService;
import com.ticketmaster.eventservice.service.PerformerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profiles")
public class PerformerProfileController {
    private final PerformerProfileService service;

    public PerformerProfileController(PerformerProfileService service) {
        this.service = service;
    }

    @PostMapping public PerformerProfileDto create(@RequestBody PerformerProfileRequestDto d){ return service.create(d);}
    @GetMapping public List<PerformerProfileDto> all(){ return service.getAll();}
    @DeleteMapping("/{id}") public void delete(@PathVariable Integer id){ service.delete(id);}
}
