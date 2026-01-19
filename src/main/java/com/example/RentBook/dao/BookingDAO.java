package com.example.RentBook.dao;

import com.example.RentBook.model.Booking;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class BookingDAO {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Méthode pour trouver toutes les réservations d'un véhicule
     */
    public List<Booking> findBookingsByVehicle(Long vehicleId) {
        String jpql = "SELECT b FROM Booking b WHERE b.vehicle.id = :vehicleId ORDER BY b.bookingDate DESC";
        TypedQuery<Booking> query = entityManager.createQuery(jpql, Booking.class);
        query.setParameter("vehicleId", vehicleId);
        return query.getResultList();
    }
}
