package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Vehicle;
import com.pluralsight.dealership.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }
    @GetMapping("/make")
    public List<Vehicle> getVehiclesByMake(@RequestParam String make) {
        return vehicleService.getVehiclesByMake(make);
    }

    @GetMapping("/model")
    public List<Vehicle> getVehiclesByModel(@RequestParam String model) {
        return vehicleService.getVehiclesByModel(model);
    }

    @GetMapping("/color")
    public List<Vehicle> getVehiclesByColor(@RequestParam String color) {
        return vehicleService.getVehiclesByColor(color);
    }

    @GetMapping("/type")
    public List<Vehicle> getVehiclesByType(@RequestParam String type) {
        return vehicleService.getVehiclesByType(type);
    }
    @GetMapping("/price")
    public List<Vehicle> getVehiclesByPrice(
        @RequestParam BigDecimal minPrice,
        @RequestParam BigDecimal maxPrice) {
        return vehicleService.getVehiclesByPrice(minPrice, maxPrice);
    }

    @GetMapping("/year")
    public List<Vehicle> getVehiclesByYear(
        @RequestParam int minYear,
        @RequestParam int maxYear) {
        return vehicleService.getVehiclesByYear(minYear, maxYear);
    }

    @GetMapping("/mileage")
    public List<Vehicle> getVehiclesByMileage(
        @RequestParam int minMiles,
        @RequestParam int maxMiles) {
        return vehicleService.getVehiclesByMileage(minMiles, maxMiles);
    }
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }
    @PutMapping("/{vin}")
    public Vehicle updateVehicle(@PathVariable int vin, @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(vin, vehicle);
    }
    @DeleteMapping("/{vin}")
    public void deleteVehicle(@PathVariable int vin) {
        vehicleService.deleteVehicle(vin);
    }
    @GetMapping("/{vin}")
    public Vehicle getVehicleByVin(@PathVariable int vin) {
        return vehicleService.getVehicleByVin(vin);
    }
}