package com.example.cabBooking.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,name="user_name")
        private String name;

    @Column(nullable = false,unique = true,name="email")
    private String email;

    @Column(nullable = false,unique = true)
    private String phoneNumber;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Booking> bookingList=new ArrayList<>();

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Rating> ratingList=new ArrayList<>();
}
