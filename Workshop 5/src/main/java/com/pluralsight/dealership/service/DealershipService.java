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
    public Dealership addDealership(Dealership dealership) {
        return dealershipRepository.save(dealership);
    }
    public Dealership getDealershipById(int id) {
        return dealershipRepository.findById(id).orElse(null);
    }
    public void deleteDealership(int id) {
        dealershipRepository.deleteById(id);
    }

    public Dealership updateDealership(int id, Dealership updatedDealership) {

        Dealership existingDealership = dealershipRepository.findById(id).orElse(null);

        if (existingDealership == null) {
            return null;
        }

        existingDealership.setName(updatedDealership.getName());
        existingDealership.setAddress(updatedDealership.getAddress());
        existingDealership.setPhone(updatedDealership.getPhone());

        return dealershipRepository.save(existingDealership);
    }
}