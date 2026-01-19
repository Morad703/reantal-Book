package com.example.RentBook.service;

import com.example.RentBook.model.Vehicle;
import java.util.List;

public interface VehicleService {
    
    // CRUD Operations
    Vehicle createVehicle(Vehicle vehicle);
    Vehicle updateVehicle(Long id, Vehicle vehicle);
    void deleteVehicle(Long id);
    
    // Read Operations
    List<Vehicle> getAllVehicles();
    Vehicle getVehicleById(Long id);
    List<Vehicle> getAvailableVehicles();
    
    // Business Logic
    Vehicle getMostExpensiveVehicle();  // EXIGENCE: JPQL déjà dans Repository
    
    // Additional Methods
    List<Vehicle> getVehiclesByBrand(String brand);
    long countVehicles();
}