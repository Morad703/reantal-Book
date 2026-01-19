package com.example.RentBook.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private Double dailyRate;
    private Boolean available;

    @OneToMany(
        mappedBy = "vehicle",
        cascade = CascadeType.REMOVE,
        orphanRemoval = true
    )
    @JsonManagedReference
    private List<Booking> bookings;
}
