package com.example.cabBooking.controller;


import com.example.cabBooking.entity.Cab;
import com.example.cabBooking.entity.Driver;
import com.example.cabBooking.repository.CabRepository;
import com.example.cabBooking.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService driverService;
    private final CabRepository cabRepository;

    public DriverController(DriverService driverService,
                            CabRepository cabRepository) {
        this.driverService = driverService;
        this.cabRepository = cabRepository;
    }

    @PostMapping("/{driverId}")
    public ResponseEntity<Driver> addDriver(@RequestBody Driver driver,@PathVariable Long driverId) {
        Cab cab=cabRepository.findById(driverId).orElse(null);
        driver.setCab(cab);
        return ResponseEntity.ok(driverService.addDriver(driver));
    }

    @GetMapping
    public ResponseEntity<List<Driver>> getAllDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Driver> getDriverById(@PathVariable Long id) {
        return ResponseEntity.ok(driverService.getDriverById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/{cabId}/{driverId}")
    public ResponseEntity<?> assignCabToDriver(@PathVariable Long cabId,@PathVariable Long driverId){
        driverService.assignCab(cabId,driverId);
        return ResponseEntity.ok("Assigned!!");
    }
    @GetMapping("/getCab/{driverId}")
    private ResponseEntity<?> getCabOfTheDriver(@PathVariable Long driverId){
      return ResponseEntity.ok(driverService.getDriverById(driverId).getCab());
    }

}

