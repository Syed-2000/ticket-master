package com.ticketmaster.eventservice.service.impl;

import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.entity.*;
import com.ticketmaster.eventservice.repository.*;
import com.ticketmaster.eventservice.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EventServiceImpl implements EventService {


    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final PerformerRepository performerRepository;

    public EventServiceImpl(EventRepository eventRepository, VenueRepository venueRepository, PerformerRepository performerRepository) {
        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
        this.performerRepository = performerRepository;
    }

    public EventResponseDto create(EventRequestDto dto) {
        Event event = new Event();
        event.setName(dto.name);
        event.setDateTime(dto.dateTime);
        event.setType(dto.type);

        Venue venue = venueRepository.findById(dto.venueId)
                .orElseThrow(() -> new RuntimeException("Venue not found"));
        event.setVenue(venue);

        Set<Performer> performers = performerRepository.findByIdIn(dto.performerIds);
        event.setPerformers(performers);

        return map(eventRepository.save(event));
    }

    public EventResponseDto get(Integer id) {
        return map(eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found")));
    }

    public List<EventResponseDto> getAll() {
        return eventRepository.findAll().stream().map(this::map).toList();
    }

    public EventResponseDto update(Integer id, EventRequestDto dto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setName(dto.name);
        event.setDateTime(dto.dateTime);
        event.setType(dto.type);

        if (dto.venueId != null) {
            Venue venue = venueRepository.findById(dto.venueId).orElseThrow();
            event.setVenue(venue);
        }

        if (dto.performerIds != null) {
            Set<Performer> performers = performerRepository.findByIdIn(dto.performerIds);
            event.setPerformers(performers);
        }

        return map(eventRepository.save(event));
    }

    public void delete(Integer id) {
        eventRepository.deleteById(id);
    }

    public void addPerformer(Integer eventId, Integer performerId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        Performer performer = performerRepository.findById(performerId)
                .orElseThrow(() -> new RuntimeException("Performer not found"));

        event.getPerformers().add(performer);

        eventRepository.save(event);
    }

    private EventResponseDto map(Event e) {
        EventResponseDto dto = new EventResponseDto();

        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setDateTime(e.getDateTime());
        dto.setType(e.getType());

        Venue v = e.getVenue();
        if (v != null) {
            VenueDto vd = new VenueDto();
            vd.setId(v.getId());
            vd.setAddress(v.getAddress());
            vd.setCapacity(v.getCapacity());
            dto.setVenue(vd);
        }

        dto.setPerformers(
                e.getPerformers().stream().map(p -> {
                    PerformerDto pd = new PerformerDto();
                    pd.setId(p.getId());
                    pd.setType(p.getType());
                    pd.setTime(p.getTime());

                    pd.setProfiles(
                            p.getPerformerProfile().stream().map(pp -> {
                                PerformerProfileDto d = new PerformerProfileDto();
                                d.setId(pp.getId());
                                d.setName(pp.getName());
                                d.setPortfolio(pp.getPortfolio());
                                d.setDescription(pp.getDescription());
                                return d;
                            }).toList()
                    );

                    return pd;
                }).toList()
        );

        return dto;
    }
}
