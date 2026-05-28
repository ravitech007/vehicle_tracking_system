package com.amb.vehicle.track.entry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingEntityRepository extends JpaRepository<ParkingEntity, Long> {
    Optional<ParkingEntity> findByVehicleNumberAndActiveTrue(String vehicleNumber);
}
