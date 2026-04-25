package com.example.smart_parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_parking.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}