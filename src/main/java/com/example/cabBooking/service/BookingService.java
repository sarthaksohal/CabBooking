package com.example.cabBooking.service;

import com.example.cabBooking.entity.Booking;
import com.example.cabBooking.entity.Driver;
import com.example.cabBooking.entity.User;
import com.example.cabBooking.entity.type.BookingStatus;
import com.example.cabBooking.repository.BookingRepository;
import com.example.cabBooking.repository.DriverRepository;
import com.example.cabBooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DriverRepository driverRepository;

    public void assignBookingToDriver(Long userId,Long driverId,double fare,String pickUpLocation,String dropLocation){
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("No User Found"));
         Driver driver=driverRepository.findById(driverId).orElseThrow(()->new RuntimeException(("No Driver Found!!")));
        Booking booking= Booking.builder()
                .driver(driver)
                .user(user).bookingStatus(BookingStatus.COMPLETED)
        .pickupLocation(pickUpLocation).
                dropLocation(dropLocation).
                fare(fare).build();
        bookingRepository.save(booking);
    }

    public List<Booking> getDriverForUser(Long userId) {
        List<Booking> bookings=bookingRepository.findByUser_id(userId);
    return bookings;
    }

    public List<Booking> getDriversAllRide(Long driverId) {
        List<Booking> bookingList=bookingRepository.findByDriverDriverId(driverId);
        return bookingList;
    }
}
