package com.example.cabBooking.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ratingId;

    private int ratingUserGive;
    @ManyToOne()
    @JoinColumn
    private User user;

    @ManyToOne()
    @JoinColumn
    private Driver driver;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
