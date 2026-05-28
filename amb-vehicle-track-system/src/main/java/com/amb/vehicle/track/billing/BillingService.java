package com.amb.vehicle.track.billing;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.amb.vehicle.track.event.VehicleExistEvent;

@Service
public class BillingService {
    private final BillingRepository billingRepository;

    public BillingService(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    @EventListener
    public void handleExistBillingSave(VehicleExistEvent event) {
        Duration duration = Duration.between(event.exitTime(), LocalDateTime.now());
        double billAmount = Math.max(20, duration.toMinutes() / 60) * 50; // Example billing logic: $50 per hour,
                                                                          // minimum $10
        BillingEntity billingEntity = new BillingEntity();
        billingEntity.setVehicleNumber(event.vehicleNumber());
        billingEntity.setAmount(billAmount);
        billingEntity.setPaid(true);
        billingEntity.setBillingTime(LocalDateTime.now());
        billingRepository.save(billingEntity);
        System.out.println("Billing saved for vehicle: " + event.vehicleNumber() + ", Amount: " + billAmount);
    }
}
