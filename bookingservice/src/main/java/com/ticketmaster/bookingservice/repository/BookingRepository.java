package com.ticketmaster.bookingservice.repository;

import com.ticketmaster.bookingservice.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
}
