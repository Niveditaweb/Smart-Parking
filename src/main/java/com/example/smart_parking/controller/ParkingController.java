package com.example.smart_parking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.smart_parking.model.Booking;
import com.example.smart_parking.model.Slot;
import com.example.smart_parking.service.ParkingService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ParkingController {

    @Autowired
    private ParkingService service;

    @GetMapping("/slots")
    public List<Slot> getSlots() {
        return service.getAvailableSlots();
    }

    @PostMapping("/book/{userId}")
    public Booking book(@PathVariable Long userId, 
                        @org.springframework.web.bind.annotation.RequestParam String vehicleType, 
                        @org.springframework.web.bind.annotation.RequestParam String location,
                        @org.springframework.web.bind.annotation.RequestParam String area,
                        @org.springframework.web.bind.annotation.RequestParam int duration) {
        return service.bookSlot(userId, vehicleType, location, area, duration);
    }
}