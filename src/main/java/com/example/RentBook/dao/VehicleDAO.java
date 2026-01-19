package com.example.RentBook.dao;

import com.example.RentBook.model.Vehicle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class VehicleDAO {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Méthode pour trouver le véhicule le plus cher
     * Utilisation EntityManager (examen)
     */
    public Vehicle findMostExpensiveVehicle() {
        String jpql = "SELECT v FROM Vehicle v ORDER BY v.dailyRate DESC";
        TypedQuery<Vehicle> query = entityManager.createQuery(jpql, Vehicle.class);
        query.setMaxResults(1);
        List<Vehicle> result = query.getResultList();
        return result.isEmpty() ? null : result.get(0);
    }
}
