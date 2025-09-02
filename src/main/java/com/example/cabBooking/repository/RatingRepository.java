package com.example.cabBooking.repository;

import com.example.cabBooking.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating,Long> {
List<Rating> findByDriverDriverId(Long driverId);
}
