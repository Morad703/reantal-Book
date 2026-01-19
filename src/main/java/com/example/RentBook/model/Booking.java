package com.example.RentBook.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientName;

    private LocalDate bookingDate;

    private Integer numberOfDays;

    @ManyToOne
    @JoinColumn(name = "car_id")
    @JsonBackReference
    private Vehicle vehicle;

       @Transient
    public Double getTotalPrice() {
        if (vehicle != null && vehicle.getDailyRate() != null && numberOfDays != null) {
            return vehicle.getDailyRate() * numberOfDays;
        }
        return 0.0;
    }
}
