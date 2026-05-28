package com.amb.vehicle.track;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class AmbVehicleTrackSystemApplicationTests {

	@Test
	void contextLoads() {
		ApplicationModules modules = ApplicationModules.of(AmbVehicleTrackSystemApplication.class);
		modules.verify();
		new Documenter(modules).writeDocumentation();

	}

}
