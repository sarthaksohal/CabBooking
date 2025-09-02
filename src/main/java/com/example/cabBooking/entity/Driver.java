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
public class Driver {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long driverId;

    @Column(name="driver_name")
    private String name;

    @Column(name="license_number",unique = true)
    private String licenseNumber;

    @Column(name="phone_number",unique = true)
    private String phoneNumber;

    @OneToOne(cascade = {CascadeType.ALL})
    @JoinColumn()
    private Cab cab;

    @OneToMany(mappedBy = "driver")
    @JsonIgnore
    private List<Booking> bookingList=new ArrayList<>();

    @OneToMany(mappedBy = "driver")
    @JsonIgnore
    private List<Rating> ratingList=new ArrayList<>();
}
