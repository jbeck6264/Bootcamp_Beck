package com.pluralsight.dealership.repository;

import com.pluralsight.dealership.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    List<Vehicle> findByMakeIgnoreCase(String make);

    List<Vehicle> findByModelIgnoreCase(String model);

    List<Vehicle> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    List<Vehicle> findByYearBetween(int minYear, int maxYear);

    List<Vehicle> findByColorIgnoreCase(String color);

    List<Vehicle> findByOdometerBetween(int minMiles, int maxMiles);

    List<Vehicle> findByVehicleTypeIgnoreCase(String vehicleType);
}