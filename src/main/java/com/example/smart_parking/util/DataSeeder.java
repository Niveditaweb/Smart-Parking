package com.example.smart_parking.util;

import com.example.smart_parking.model.Slot;
import com.example.smart_parking.repository.BookingRepository;
import com.example.smart_parking.repository.FineRepository;
import com.example.smart_parking.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private SlotRepository slotRepo;

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private FineRepository fineRepo;

    @Override
    public void run(String... args) throws Exception {
        if (slotRepo.count() == 0 || slotRepo.count() < 10) {
            // Delete existing test data to clear FKs constraints safely
            fineRepo.deleteAll();
            bookingRepo.deleteAll();
            slotRepo.deleteAll();

            List<Slot> slotsToSave = new ArrayList<>();
            String[] cities = {"Hubli", "Dharwad", "Gadag", "Haveri"};
            
            for (String city : cities) {
                for (int i = 1; i <= 10; i++) {
                    String area = "Area " + i;
                    for (int j = 1; j <= 25; j++) {
                        Slot slot = new Slot();
                        slot.setCity(city);
                        slot.setArea(area);
                        slot.setType(j % 2 == 0 ? "BIKE" : "CAR");
                        slot.setStatus("FREE");
                        slotsToSave.add(slot);
                    }
                }
            }
            slotRepo.saveAll(slotsToSave);
            System.out.println("====== SEEDED 1,000 DEFAULT PARKING SLOTS ======");
        }
    }
}
