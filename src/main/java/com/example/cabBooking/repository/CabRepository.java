package com.example.cabBooking.repository;

import com.example.cabBooking.entity.Cab;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CabRepository extends JpaRepository<Cab, Long> {
}