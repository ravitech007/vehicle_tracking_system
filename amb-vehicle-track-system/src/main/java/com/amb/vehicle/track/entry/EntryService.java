package com.amb.vehicle.track.entry;

import java.time.LocalDateTime;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.amb.vehicle.track.allocation.SlotEntityService;
import com.amb.vehicle.track.event.VehicleEntryEvent;

@Service
public class EntryService {
    // save entry,
    // allocate slot,
    // send notification
    private ParkingEntityRepository parkingEntityRepository;
    private ApplicationEventPublisher eventPublisher;
    private SlotEntityService slotEntityService;

    EntryService(ParkingEntityRepository parkingEntityRepository, ApplicationEventPublisher eventPublisher,
            SlotEntityService slotEntityService) {
        this.parkingEntityRepository = parkingEntityRepository;
        this.eventPublisher = eventPublisher;
        this.slotEntityService = slotEntityService;
    }

    // vehicle entry register
    public void registerEntry(String vehicleNumber) {
        slotEntityService.nextAvailableSlot()
                .orElseThrow(() -> new RuntimeException("No available slot found for vehicle: "));
        ParkingEntity entry = new ParkingEntity();
        entry.setVehicleNumber(vehicleNumber);
        entry.setEntryTime(LocalDateTime.now());
        entry.setActive(true);
        parkingEntityRepository.save(entry);
        eventPublisher.publishEvent(new VehicleEntryEvent(vehicleNumber, entry.getEntryTime()));
    }

}
