package com.example.cabBooking.repository;

import com.example.cabBooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Booking findByUserId(Long userId);

    List<Booking> findByUser_id(Long userId);

 List<Booking> findByDriverDriverId(Long driverId);


    // Find all bookings by Driver's id
//    List<Booking> findAllByDriverId(Long driverId);
}