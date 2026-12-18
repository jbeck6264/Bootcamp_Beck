package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public List<Vehicle> getVehiclesByMake(String make) {
        return vehicleRepository.findByMakeIgnoreCase(make);
    }

    public List<Vehicle> getVehiclesByModel(String model) {
        return vehicleRepository.findByModelIgnoreCase(model);
    }

    public List<Vehicle> getVehiclesByPrice(BigDecimal minPrice, BigDecimal maxPrice) {
        return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public List<Vehicle> getVehiclesByYear(int minYear, int maxYear) {
        return vehicleRepository.findByYearBetween(minYear, maxYear);
    }

    public List<Vehicle> getVehiclesByColor(String color) {
        return vehicleRepository.findByColorIgnoreCase(color);
    }

    public List<Vehicle> getVehiclesByMileage(int minMiles, int maxMiles) {
        return vehicleRepository.findByOdometerBetween(minMiles, maxMiles);
    }

    public List<Vehicle> getVehiclesByType(String vehicleType) {
        return vehicleRepository.findByVehicleTypeIgnoreCase(vehicleType);
    }
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
    public Vehicle updateVehicle(int vin, Vehicle vehicle) {
        vehicle.setVin(vin);
        return vehicleRepository.save(vehicle);
    }
    public void deleteVehicle(int vin) {
        vehicleRepository.deleteById(vin);
    }
    public Vehicle getVehicleByVin(int vin) {
        return vehicleRepository.findById(vin).orElse(null);
    }
}