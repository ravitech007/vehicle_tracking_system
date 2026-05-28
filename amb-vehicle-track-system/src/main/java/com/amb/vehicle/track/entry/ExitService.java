package com.amb.vehicle.track.entry;

import java.time.LocalDateTime;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.amb.vehicle.track.event.VehicleExistEvent;

@Service
public class ExitService {
    private final ParkingEntityRepository parkingEntityRepository;
    private final ApplicationEventPublisher eventPublisher;

    ExitService(ParkingEntityRepository parkingEntityRepository, ApplicationEventPublisher eventPublisher) {
        this.parkingEntityRepository = parkingEntityRepository;
        this.eventPublisher = eventPublisher;
    }

    public void processVehicleExit(String vehicleNumber) {
        // logic to process vehicle exit, calculate parking duration, and generate bill
        System.out.println("Processing exit for vehicle: " + vehicleNumber);
        ParkingEntity entry = parkingEntityRepository.findByVehicleNumberAndActiveTrue(vehicleNumber)
                .orElseThrow(
                        () -> new RuntimeException("Active parking entry not found for vehicle: " + vehicleNumber));
        entry.setExitTime(LocalDateTime.now());
        entry.setActive(false);
        parkingEntityRepository.save(entry);
        eventPublisher.publishEvent(new VehicleExistEvent(vehicleNumber, entry.getExitTime()));

    }
}
