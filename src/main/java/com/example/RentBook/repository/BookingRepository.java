package com.example.RentBook.repository;

import com.example.RentBook.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    // Trouver toutes les réservations d'un véhicule
    List<Booking> findByVehicleId(Long vehicleId);
    
    // Méthodes utiles supplémentaires
    List<Booking> findByClientName(String clientName);
    List<Booking> findByClientNameContainingIgnoreCase(String clientName);
}