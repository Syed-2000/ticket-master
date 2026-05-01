package com.ticketmaster.bookingservice.repository;

import com.ticketmaster.bookingservice.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
}
