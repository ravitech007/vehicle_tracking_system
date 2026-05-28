package com.amb.vehicle.track.event;

import java.time.LocalDateTime;

public record VehicleEntryEvent(String vehicleNumber, LocalDateTime entryTime) {

}
