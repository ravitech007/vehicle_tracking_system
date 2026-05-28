package com.amb.vehicle.track.allocation;

import java.util.Optional;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.amb.vehicle.track.event.VehicleEntryEvent;
import com.amb.vehicle.track.event.VehicleExistEvent;

@Service
public class SlotEntityService {
    private SlotEntityRepository slotEntityRepository;

    SlotEntityService(SlotEntityRepository slotEntityRepository) {
        this.slotEntityRepository = slotEntityRepository;
    }

    @EventListener
    public void allocateSlot(VehicleEntryEvent event) {
        // logic to allocate slot based on vehicle type, availability, etc.
        // find first available slot and mark it as occupied
        // slot availabe register vechicle entry time and vehicle number
        SlotEntity slot = slotEntityRepository.findFirstByOccupiedFalse()
                .orElseThrow(() -> new RuntimeException("No available slot found"));
        slot.setOccupied(true);
        slot.setVehicleNumber(event.vehicleNumber());
        slotEntityRepository.save(slot);
    }

    @EventListener
    public void releaseSlot(VehicleExistEvent event) {
        // logic to allocate slot based on vehicle type, availability, etc.
        // find first available slot and mark it as occupied
        // slot availabe register vechicle entry time and vehicle number
        SlotEntity slot = slotEntityRepository.findFirstByVehicleNumberAndOccupiedTrue(event.vehicleNumber())
                .orElseThrow(() -> new RuntimeException(
                        "No available slot found with vehicle number: " + event.vehicleNumber()));
        slot.setOccupied(false);
        slot.setVehicleNumber(null);
        slotEntityRepository.save(slot);
        System.out.println("Slot released for vehicle: " + event.vehicleNumber());
    }

    public Optional<SlotEntity> nextAvailableSlot() {
        return slotEntityRepository.findFirstByOccupiedFalse();
    }
}
