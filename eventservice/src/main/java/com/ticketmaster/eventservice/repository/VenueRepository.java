package com.ticketmaster.eventservice.repository;

import com.ticketmaster.eventservice.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Integer> {}