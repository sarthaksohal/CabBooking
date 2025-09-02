package com.example.cabBooking.controller;

import com.example.cabBooking.entity.Booking;
import com.example.cabBooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/assign/user/{userId}/driver/{driverId}")
    public ResponseEntity<?> assignUserToDriver(@PathVariable Long userId,
                                                @PathVariable Long driverId,
                                                @RequestParam("fare") String fare,
                                                @RequestParam("pickupLocation")String pickupLocation,
                                                @RequestParam("dropLocation") String dropLocation){
        bookingService.assignBookingToDriver(userId,driverId,Double.valueOf(fare),pickupLocation,dropLocation);
    return ResponseEntity.ok("User Assigned Succesfully");
    }
    @GetMapping("/get/user/{userId}")
    public ResponseEntity<?> getDriver(@PathVariable Long userId){
        List<Booking> booking=bookingService.getDriverForUser(userId);
        return ResponseEntity.ok(booking);
    }
    @GetMapping("/get/driver/{driverId}")
    public ResponseEntity<?> getAllUsersForDriver(@PathVariable Long driverId){
        List<Booking> booking=bookingService.getDriversAllRide(driverId);
        return ResponseEntity.ok(booking);
    }


}

