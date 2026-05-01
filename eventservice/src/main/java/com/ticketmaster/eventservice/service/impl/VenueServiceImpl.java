package com.ticketmaster.eventservice.service.impl;

import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.entity.*;
import com.ticketmaster.eventservice.repository.VenueRepository;
import com.ticketmaster.eventservice.service.VenueService;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
public class VenueServiceImpl implements VenueService {

    private final VenueRepository repo;
    private final ObjectMapper objectMapper;

    public VenueServiceImpl(VenueRepository repo, ObjectMapper objectMapper) {
        this.repo = repo;
        this.objectMapper = objectMapper;
    }

    public VenueDto create(VenueRequestDto dto) {
        try {
            Venue v = new Venue();
            v.setAddress(dto.getAddress());
            v.setCapacity(dto.getCapacity());

            // Convert JSON → String
            v.setSeatMap(objectMapper.writeValueAsString(dto.getSeatMap()));

            return map(repo.save(v));

        } catch (Exception e) {
            throw new RuntimeException("JSON error", e);
        }
    }

    public VenueDto get(Integer id) {
        return map(repo.findById(id).orElseThrow());
    }

    public List<VenueDto> getAll() {
        return repo.findAll().stream().map(this::map).toList();
    }

    public VenueDto update(Integer id, VenueRequestDto dto) {
        try {
            Venue v = repo.findById(id).orElseThrow();

            v.setAddress(dto.getAddress());
            v.setCapacity(dto.getCapacity());
            v.setSeatMap(objectMapper.writeValueAsString(dto.getSeatMap()));

            return map(repo.save(v));

        } catch (Exception e) {
            throw new RuntimeException("JSON error", e);
        }
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    private VenueDto map(Venue v) {
        try {
            VenueDto dto = new VenueDto();
            dto.setId(v.getId());
            dto.setAddress(v.getAddress());
            dto.setCapacity(v.getCapacity());

            // Convert String → JSON
            dto.setSeatMap(objectMapper.readValue(v.getSeatMap(), Map.class));

            return dto;

        } catch (Exception e) {
            throw new RuntimeException("JSON parse error", e);
        }
    }
}
