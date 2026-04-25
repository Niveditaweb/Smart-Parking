package com.example.smart_parking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smart_parking.model.Booking;
import com.example.smart_parking.model.Slot;
import com.example.smart_parking.model.User;
import com.example.smart_parking.repository.BookingRepository;
import com.example.smart_parking.repository.SlotRepository;
import com.example.smart_parking.repository.UserRepository;

@Service
public class ParkingService {

    @Autowired
    private SlotRepository slotRepo;

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private UserRepository userRepo;

    public List<Slot> getAvailableSlots() {
        return slotRepo.findAll().stream()
                .filter(s -> s.getStatus().equals("FREE"))
                .toList();
    }

    public Booking bookSlot(Long userId, String vehicleType, String location, String area, int duration) {

        User user = userRepo.findById(userId).orElseThrow();

        Slot slot = slotRepo.findAll().stream()
                .filter(s -> s.getStatus().equals("FREE") 
                          && s.getType().equalsIgnoreCase(vehicleType) 
                          && s.getCity() != null 
                          && s.getCity().equalsIgnoreCase(location)
                          && s.getArea() != null
                          && s.getArea().equalsIgnoreCase(area))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No free slots"));

        slot.setStatus("OCCUPIED");
        slotRepo.save(slot);

        double rate = vehicleType.equalsIgnoreCase("CAR") ? 50.0 : 20.0;
        double price = duration * rate;

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSlot(slot);
        booking.setTimeIn(LocalDateTime.now());
        booking.setStatus("PENDING");
        booking.setVehicleType(vehicleType);
        booking.setLocation(location);
        booking.setDuration(duration);
        booking.setPrice(price);

        return bookingRepo.save(booking);
    }
}