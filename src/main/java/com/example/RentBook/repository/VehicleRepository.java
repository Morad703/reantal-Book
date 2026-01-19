package com.example.RentBook.repository;

import com.example.RentBook.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    
    // EXIGENCE du projet : JPQL pour trouver le véhicule le plus cher
    @Query("SELECT v FROM Vehicle v ORDER BY v.dailyRate DESC LIMIT 1")
    Vehicle findMostExpensiveVehicle();
    
    // Méthodes utiles supplémentaires
    List<Vehicle> findByAvailableTrue();
    List<Vehicle> findByBrand(String brand);
    List<Vehicle> findByModelContainingIgnoreCase(String model);
}