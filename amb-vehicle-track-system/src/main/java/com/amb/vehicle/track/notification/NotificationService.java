package com.amb.vehicle.track.notification;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.amb.vehicle.track.event.VehicleEntryEvent;
import com.amb.vehicle.track.event.VehicleExistEvent;

@Service
public class NotificationService {
    // send notification to user
    @EventListener
    public void sendNotificationVehicleEntry(VehicleEntryEvent event) {
        // logic to send notification (e.g., email, SMS, push notification)
        System.out
                .println("Notification sent for vehicle entry: " + event.vehicleNumber() + " at " + event.entryTime());
    }

    @EventListener
    public void sendNotificationVehicleExist(VehicleExistEvent event) {
        // logic to send notification (e.g., email, SMS, push notification)
        System.out
                .println("Notification sent for vehicle exit: " + event.vehicleNumber() + " at " + event.exitTime());
    }
}
