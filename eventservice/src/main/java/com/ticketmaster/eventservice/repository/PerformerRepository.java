package com.ticketmaster.eventservice.repository;

import com.ticketmaster.eventservice.entity.Performer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface PerformerRepository extends JpaRepository<Performer, Integer> {
    Set<Performer> findByIdIn(List<Integer> ids);
}
