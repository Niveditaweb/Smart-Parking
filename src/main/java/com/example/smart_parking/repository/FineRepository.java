package com.example.smart_parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_parking.model.Fine;

public interface FineRepository extends JpaRepository<Fine, Long> {
}