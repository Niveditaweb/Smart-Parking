package com.example.smart_parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_parking.model.Slot;

public interface SlotRepository extends JpaRepository<Slot, Long> {
}