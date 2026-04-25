package com.example.smart_parking.controller;

import com.example.smart_parking.model.*;
import com.example.smart_parking.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminService service;

    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return service.getAllBookings();
    }

    @PostMapping("/slot")
    public Slot createSlot(@RequestBody Slot slot) {
        return service.createSlot(slot);
    }

    @DeleteMapping("/slot/{id}")
    public void deleteSlot(@PathVariable Long id) {
        service.deleteSlot(id);
    }

    @GetMapping("/slots")
    public List<Slot> getAllSlots() {
        return service.getAllSlots();
    }

    @PostMapping("/fine/{bookingId}")
    public Fine generateFine(@PathVariable Long bookingId) {
        Booking booking = new Booking();
        booking.setId(bookingId);
        return service.generateFine(booking);
    }

    @PostMapping("/approve/{bookingId}")
    public Booking approveBooking(@PathVariable Long bookingId) {
        return service.approveBooking(bookingId);
    }

    @PostMapping("/reject/{bookingId}")
    public Booking rejectBooking(@PathVariable Long bookingId) {
        return service.rejectBooking(bookingId);
    }
}