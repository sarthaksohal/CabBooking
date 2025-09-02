package com.example.cabBooking.controller;


import com.example.cabBooking.entity.Cab;
import com.example.cabBooking.entity.Driver;
import com.example.cabBooking.repository.DriverRepository;
import com.example.cabBooking.service.CabService;
import com.example.cabBooking.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cabs")
public class CabController {

    private final CabService cabService;

    private final DriverService driverService;
    private final DriverRepository driverRepository;

    public CabController(CabService cabService,DriverService driverService,
                         DriverRepository driverRepository) {
        this.cabService = cabService;
        this.driverService=driverService;
        this.driverRepository = driverRepository;
    }

    @PostMapping
    public ResponseEntity<Cab> addCab(@RequestBody Cab cab) {
        return ResponseEntity.ok(cabService.addCab(cab));
    }

    @GetMapping
    public ResponseEntity<List<Cab>> getAllCabs() {
        return ResponseEntity.ok(cabService.getAllCabs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cab> getCabById(@PathVariable Long id) {
        return cabService.getCabById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCab(@PathVariable Long id) {
        cabService.deleteCab(id);
        return ResponseEntity.noContent().build();
    }
}
