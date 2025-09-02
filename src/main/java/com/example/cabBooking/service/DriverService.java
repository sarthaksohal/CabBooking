package com.example.cabBooking.service;


import com.example.cabBooking.entity.Cab;
import com.example.cabBooking.entity.Driver;
import com.example.cabBooking.repository.CabRepository;
import com.example.cabBooking.repository.DriverRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    private final DriverRepository driverRepository;
    private final CabRepository cabRepository;

    public DriverService(DriverRepository driverRepository, CabRepository cabRepository) {
        this.driverRepository = driverRepository;
        this.cabRepository = cabRepository;
    }

    public Driver addDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver getDriverById(Long driverId) {
        return driverRepository.findById(driverId).orElse(null);
    }

    public void deleteDriver(Long driverId) {
        driverRepository.deleteById(driverId);
    }
@Transactional
        public void assignCab(Long cabId, Long driverId) {
            Cab cab=cabRepository.findById(cabId).orElseThrow(()->new RuntimeException("Cab Not found!!"));
            Driver driver=driverRepository.findById(driverId).orElseThrow(()->new RuntimeException(("Driver not found!!")));
            driver.setCab(cab);
        }
}

