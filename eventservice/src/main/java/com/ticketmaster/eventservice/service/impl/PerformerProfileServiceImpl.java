package com.ticketmaster.eventservice.service.impl;

import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.entity.*;
import com.ticketmaster.eventservice.repository.*;
import com.ticketmaster.eventservice.service.PerformerProfileService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerformerProfileServiceImpl implements PerformerProfileService {

    private final PerformerProfileRepository repo;
    private final PerformerRepository performerRepository;

    public PerformerProfileServiceImpl(PerformerProfileRepository repo, PerformerRepository performerRepository) {
        this.repo = repo;
        this.performerRepository = performerRepository;
    }

    public PerformerProfileDto create(PerformerProfileRequestDto dto) {
        Performer performer = performerRepository.findById(dto.performerId)
                .orElseThrow();

        PerformerProfile p = new PerformerProfile();
        p.setName(dto.name);
        p.setPortfolio(dto.portfolio);
        p.setDescription(dto.description);
        p.setPerformer(performer);

        return map(repo.save(p));
    }

    public List<PerformerProfileDto> getAll() {
        return repo.findAll().stream().map(this::map).toList();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    private PerformerProfileDto map(PerformerProfile p) {
        PerformerProfileDto dto = new PerformerProfileDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPortfolio(p.getPortfolio());
        dto.setDescription(p.getDescription());
        return dto;
    }
}