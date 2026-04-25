package com.example.smart_parking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smart_parking.model.Booking;
import com.example.smart_parking.model.Fine;
import com.example.smart_parking.model.Slot;
import com.example.smart_parking.repository.BookingRepository;
import com.example.smart_parking.repository.FineRepository;
import com.example.smart_parking.repository.SlotRepository;
import com.example.smart_parking.util.QrCodeUtil;

@Service
public class AdminService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private FineRepository fineRepo;

    @Autowired
    private SlotRepository slotRepo;

    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    public Slot createSlot(Slot slot) {
        slot.setStatus("FREE");
        return slotRepo.save(slot);
    }

    public void deleteSlot(Long id) {
        slotRepo.deleteById(id);
    }

    public List<Slot> getAllSlots() {
        return slotRepo.findAll();
    }

    public Fine generateFine(Booking booking) {
        Fine fine = new Fine();
        fine.setBooking(booking);
        fine.setAmount(100);
        fine.setStatus("UNPAID");

        return fineRepo.save(fine);
    }

    public Booking approveBooking(Long id) {
        Booking booking = bookingRepo.findById(id).orElseThrow();
        booking.setStatus("APPROVED");
        String qrData = "Booking: " + booking.getId() + "\nSlot: " + booking.getSlot().getId() + "\nUser: " + booking.getUser().getName();
        booking.setQrCode(QrCodeUtil.generateQrCodeBase64(qrData));
        return bookingRepo.save(booking);
    }

    public Booking rejectBooking(Long id) {
        Booking booking = bookingRepo.findById(id).orElseThrow();
        booking.setStatus("REJECTED");
        Slot slot = booking.getSlot();
        if (slot != null) {
            slot.setStatus("FREE");
            slotRepo.save(slot);
        }
        return bookingRepo.save(booking);
    }
}