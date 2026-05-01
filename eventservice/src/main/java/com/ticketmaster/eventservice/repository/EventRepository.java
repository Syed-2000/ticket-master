package com.ticketmaster.eventservice.repository;

import com.ticketmaster.eventservice.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Integer> {
}
