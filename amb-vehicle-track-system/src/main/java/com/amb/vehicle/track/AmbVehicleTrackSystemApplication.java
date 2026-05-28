package com.amb.vehicle.track;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.amb.vehicle.track.allocation.SlotEntity;
import com.amb.vehicle.track.allocation.SlotEntityRepository;

@SpringBootApplication
public class AmbVehicleTrackSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(AmbVehicleTrackSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner initSlots(SlotEntityRepository slotRepo) {
		return args -> {
			if (slotRepo.count() == 0) {
				for (int i = 1; i <= 5; i++) {
					slotRepo.save(new SlotEntity(null, "SLOT-" + i, false, null));
				}
			}
		};
	}
}
