package com.ticketmaster.eventservice.controller;

import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.entity.*;
import com.ticketmaster.eventservice.repository.EventRepository;
import com.ticketmaster.eventservice.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;
    private final EventRepository eventRepository;

    public EventController(EventService service, EventRepository eventRepository) {
        this.service = service;
        this.eventRepository = eventRepository;
    }

    @PostMapping
    public EventResponseDto create(@RequestBody EventRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public EventResponseDto get(@PathVariable Integer id) {
        return service.get(id);
    }

    @GetMapping
    public List<EventResponseDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public EventResponseDto update(@PathVariable Integer id,
                                   @RequestBody EventRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PostMapping("/{eventId}/performers/{performerId}")
    public String addPerformer(@PathVariable Integer eventId,
                               @PathVariable Integer performerId) {
        service.addPerformer(eventId, performerId);
        return "Performer added to event";
    }
    @PostMapping("/events/fuck/{eventId}")
    public Event addPerformerObject(@PathVariable Integer eventId, @RequestBody Performer performer) {
        // 1. Load the event (and its existing performers)
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        // 2. Add the 'performer' object coming from the RequestBody
        // Without equals/hashCode, Java treats this as a DIFFERENT object than the one in the DB
        event.getPerformers().add(performer);

        // 3. Print size to see the Java-side duplication
        System.out.println("Java Set Size: " + event.getPerformers().size());

        // 4. This will trigger the Duplicate PK Exception
        return eventRepository.save(event);
    }
}
