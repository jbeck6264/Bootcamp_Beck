package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Dealership;
import com.pluralsight.dealership.service.DealershipService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipController {

    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }

    @GetMapping
    public List<Dealership> getAllDealerships() {
        return dealershipService.getAllDealerships();
    }
    @PostMapping
    public Dealership addDealership(@RequestBody Dealership dealership) {
        return dealershipService.addDealership(dealership);
    }
    @GetMapping("/{id}")
    public Dealership getDealershipById(@PathVariable int id) {
        return dealershipService.getDealershipById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteDealership(@PathVariable int id) {
        dealershipService.deleteDealership(id);
    }
    @PutMapping("/{id}")
    public Dealership updateDealership(
        @PathVariable int id,
        @RequestBody Dealership dealership) {
        return dealershipService.updateDealership(id, dealership);
    }
}