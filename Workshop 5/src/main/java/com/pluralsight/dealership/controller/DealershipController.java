package com.pluralsight.dealership.controller;

import com.pluralsight.dealership.model.Dealership;
import com.pluralsight.dealership.service.DealershipService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}