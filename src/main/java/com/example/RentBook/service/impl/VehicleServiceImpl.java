package com.example.RentBook.service.impl;

import com.example.RentBook.model.Vehicle;
import com.example.RentBook.repository.VehicleRepository;
import com.example.RentBook.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public Vehicle createVehicle(Vehicle vehicle) {
        if (vehicle.getDailyRate() <= 0) {
            throw new IllegalArgumentException("Le tarif journalier doit être supérieur à 0");
        }
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicle) {
        Vehicle existing = getVehicleById(id);

        existing.setBrand(vehicle.getBrand());
        existing.setModel(vehicle.getModel());
        existing.setDailyRate(vehicle.getDailyRate());
        existing.setAvailable(vehicle.getAvailable());

        return vehicleRepository.save(existing);
    }

    @Override
    public void deleteVehicle(Long id) {
        Vehicle vehicle = getVehicleById(id); // vérifier que le véhicule existe
        vehicleRepository.delete(vehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec ID : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getAvailableVehicles() {
        return vehicleRepository.findByAvailableTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicle getMostExpensiveVehicle() {
        Vehicle vehicle = vehicleRepository.findMostExpensiveVehicle();
        if (vehicle == null) {
            throw new RuntimeException("Aucun véhicule trouvé");
        }
        return vehicle;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getVehiclesByBrand(String brand) {
        return vehicleRepository.findByBrand(brand);
    }

    @Override
    @Transactional(readOnly = true)
    public long countVehicles() {
        return vehicleRepository.count();
    }
}
