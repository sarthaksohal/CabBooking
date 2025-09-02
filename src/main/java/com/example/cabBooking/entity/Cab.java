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
public class Cab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long cabId;

    private String carModel;

    @Column(unique = true)
    private String plateNumber;

    private boolean isAvailable;

    @JsonIgnore
    @OneToOne(mappedBy = "cab")
    private Driver driver;

}
