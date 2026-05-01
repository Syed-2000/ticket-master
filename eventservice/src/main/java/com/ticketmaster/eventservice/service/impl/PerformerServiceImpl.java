package com.ticketmaster.eventservice.service.impl;
import com.ticketmaster.eventservice.dto.*;
import com.ticketmaster.eventservice.entity.*;
import com.ticketmaster.eventservice.repository.*;
import com.ticketmaster.eventservice.service.PerformerService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PerformerServiceImpl implements PerformerService {
    private final PerformerRepository repo;

    public PerformerServiceImpl(PerformerRepository repo) {
        this.repo = repo;
    }

    public PerformerDto create(PerformerRequestDto dto) {
        Performer p = new Performer();
        p.setType(dto.type);
        p.setTime(dto.time);
        return map(repo.save(p));
    }

    public PerformerDto get(Integer id) {
        return map(repo.findById(id).orElseThrow());
    }

    public List<PerformerDto> getAll() {
        return repo.findAll().stream().map(this::map).toList();
    }

    public PerformerDto update(Integer id, PerformerRequestDto dto) {
        Performer p = repo.findById(id).orElseThrow();
        p.setType(dto.type);
        p.setTime(dto.time);
        return map(repo.save(p));
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    private PerformerDto map(Performer p) {
        PerformerDto dto = new PerformerDto();
        dto.setId(p.getId());
        dto.setType(p.getType());
        dto.setTime(p.getTime());
        return dto;
    }
}
