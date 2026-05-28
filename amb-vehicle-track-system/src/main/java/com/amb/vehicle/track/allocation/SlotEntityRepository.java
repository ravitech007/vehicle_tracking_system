package com.amb.vehicle.track.allocation;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

// SlotEntityRepository.java
public interface SlotEntityRepository extends JpaRepository<SlotEntity, Long> {

    // ✅ Find a free slot
    Optional<SlotEntity> findFirstByOccupiedFalse();

    // ✅ Find an occupied slot by vehicle number
    // was: findFirstByIsVehicleNumberAndOccupiedTrue ← WRONG
    Optional<SlotEntity> findFirstByVehicleNumberAndOccupiedTrue(String vehicleNumber);
}