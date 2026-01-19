package com.example.RentBook.service.impl;

import com.example.RentBook.model.Booking;
import com.example.RentBook.model.Vehicle;
import com.example.RentBook.repository.BookingRepository;
import com.example.RentBook.repository.VehicleRepository;
import com.example.RentBook.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {
    
    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;
    
    @Override
    public Booking createBooking(Booking booking, Long vehicleId) {
        // EXIGENCE: Vérifier la disponibilité du véhicule
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec ID: " + vehicleId));
        
        // TÂCHE 10: Règle de disponibilité
        if (!vehicle.getAvailable()) {
            throw new IllegalStateException("Le véhicule n'est pas disponible pour la réservation");
        }
        
        // Validation des dates
        if (booking.getBookingDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La date de réservation ne peut pas être dans le passé");
        }
        
        if (booking.getNumberOfDays() <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif");
        }
        
        // Associer le véhicule à la réservation
        booking.setVehicle(vehicle);
        
        // TÂCHE 11: Calcul du prix total (automatique via getter dans l'entité)
        // Le prix sera calculé automatiquement quand on appellera booking.getTotalPrice()
        
        return bookingRepository.save(booking);
    }
    
    @Override
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée avec ID: " + id));
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Booking> getBookingsByVehicleId(Long vehicleId) {
        // EXIGENCE: Utilise la méthode du Repository
        return bookingRepository.findByVehicleId(vehicleId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Double calculateTotalPrice(Long bookingId) {
        // TÂCHE 11: Calcul du prix total = dailyRate × numberOfDays
        Booking booking = getBookingById(bookingId);
        
        // Le calcul est déjà fait dans l'entité Booking via getTotalPrice()
        return booking.getTotalPrice();
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean isVehicleAvailable(Long vehicleId) {
        // TÂCHE 10: Vérifier la disponibilité d'un véhicule
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec ID: " + vehicleId));
        
        return Boolean.TRUE.equals(vehicle.getAvailable());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Booking> getBookingsByClientName(String clientName) {
        return bookingRepository.findByClientNameContainingIgnoreCase(clientName);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countBookings() {
        return bookingRepository.count();
    }
}