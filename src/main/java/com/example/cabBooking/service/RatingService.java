package com.example.cabBooking.service;

import com.example.cabBooking.entity.Driver;
import com.example.cabBooking.entity.Rating;
import com.example.cabBooking.entity.User;
import com.example.cabBooking.repository.DriverRepository;
import com.example.cabBooking.repository.RatingRepository;
import com.example.cabBooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private RatingRepository ratingRepository;

    public void addRatingFromUserInTable(Long userId,Long driverId,int userRating){
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("No User Found!!"));
        Driver driver=driverRepository.findById(driverId).orElseThrow(()->new RuntimeException("No Driver Found"));
        Rating rating= Rating.builder().
                ratingUserGive(userRating).
                user(user).
                driver(driver).
                build();
        ratingRepository.save(rating);
    }

    public List<Rating> getAverageRating(Long driverId) {
        return ratingRepository.findByDriverDriverId(driverId);
    }
}
