package com.example.smart_parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_parking.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}