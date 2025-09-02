package com.example.cabBooking.controller;

import com.example.cabBooking.entity.Rating;
import com.example.cabBooking.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rating")
public class RatingController {
    @Autowired
    private RatingService ratingService;

    @PostMapping("/user/{userId}/driver/{driverId}")
    public ResponseEntity<?> addRatingForUser(@PathVariable Long userId, @PathVariable Long driverId, @RequestParam("userRating") int userRating){
        ratingService.addRatingFromUserInTable(userId,driverId,userRating);
        return ResponseEntity.ok("added rating!!");
    }

    @GetMapping("/getRating/driver/{driverId}")
    public ResponseEntity<?> getAverageRatingFromUsers(@PathVariable Long driverId){
        List<Rating> ratingList =ratingService.getAverageRating(driverId);
        double sum=0;
        for(Rating rating:ratingList){
            sum+=rating.getRatingUserGive();
        }
        sum/= ratingList.size();
        return ResponseEntity.ok(sum);
    }
}
