package com.example.RentBook.controller;

import com.example.RentBook.model.Booking;
import com.example.RentBook.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    public Booking createBooking(@RequestBody Booking booking, @RequestParam Long vehicleId) {
        return bookingService.createBooking(booking, vehicleId);
    }

    // Vérifier la disponibilité d'un véhicule
    @GetMapping("/vehicles/{id}/availability")
    public ResponseEntity<?> isVehicleAvailable(@PathVariable Long id) {
        try {
            boolean available = bookingService.isVehicleAvailable(id);
            return ResponseEntity.ok(available);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/vehicles/{id}/bookings")
    public List<Booking> getBookingsByVehicleId(@PathVariable Long id) {
        return bookingService.getBookingsByVehicleId(id);
    }
}
