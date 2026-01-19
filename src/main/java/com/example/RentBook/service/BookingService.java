package com.example.RentBook.service;

import com.example.RentBook.model.Booking;
import java.util.List;

public interface BookingService {
    
    // CRUD Operations
    Booking createBooking(Booking booking, Long vehicleId);
    void deleteBooking(Long id);
    
    // Read Operations
    List<Booking> getAllBookings();
    Booking getBookingById(Long id);
    List<Booking> getBookingsByVehicleId(Long vehicleId);  // EXIGENCE: Endpoint spécialisé
    
    // Business Logic
    Double calculateTotalPrice(Long bookingId);  // EXIGENCE: Calcul prix total
    boolean isVehicleAvailable(Long vehicleId);   // EXIGENCE: Vérif disponibilité
    
    // Additional Methods
    List<Booking> getBookingsByClientName(String clientName);
    long countBookings();
}