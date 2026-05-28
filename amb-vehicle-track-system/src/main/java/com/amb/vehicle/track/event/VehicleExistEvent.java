package com.amb.vehicle.track.event;

import java.time.LocalDateTime;

public record VehicleExistEvent(String vehicleNumber, LocalDateTime exitTime) {

}
