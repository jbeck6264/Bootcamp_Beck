package com.pluralsight.dealership.service;

import com.pluralsight.dealership.model.Dealership;
import com.pluralsight.dealership.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {

    private final DealershipRepository dealershipRepository;

    public DealershipService(DealershipRepository dealershipRepository) {
        this.dealershipRepository = dealershipRepository;
    }

    public List<Dealership> getAllDealerships() {
        return dealershipRepository.findAll();
    }
}