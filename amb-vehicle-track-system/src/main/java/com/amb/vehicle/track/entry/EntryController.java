package com.amb.vehicle.track.entry;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parking")
public class EntryController {
    private final EntryService entryService;
    private final ExitService exitService;

    EntryController(EntryService entryService, ExitService exitService) {
        this.entryService = entryService;
        this.exitService = exitService;
    }

    @PostMapping("/entry")
    public ResponseEntity<String> registerEntry(@RequestParam String vehicleNumber) {
        entryService.registerEntry(vehicleNumber);
        return ResponseEntity.ok("Vehicle entry registered for: " + vehicleNumber);
    }

    @PostMapping("/exit")
    public ResponseEntity<String> registerExit(@RequestParam String vehicleNumber) {
        exitService.processVehicleExit(vehicleNumber);
        return ResponseEntity.ok("Vehicle exit registered for: " + vehicleNumber);
    }

}
