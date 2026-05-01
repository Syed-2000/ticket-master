package com.ticketmaster.eventservice.repository;

import com.ticketmaster.eventservice.entity.PerformerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerformerProfileRepository extends JpaRepository<PerformerProfile, Integer> {}
