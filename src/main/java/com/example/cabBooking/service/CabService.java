package com.example.cabBooking.service;


import com.example.cabBooking.entity.Cab;
import com.example.cabBooking.repository.CabRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CabService {

    private final CabRepository cabRepository;

    public CabService(CabRepository cabRepository) {
        this.cabRepository = cabRepository;
    }

    public Cab addCab(Cab cab) {
        return cabRepository.save(cab);
    }

    public List<Cab> getAllCabs() {
        return cabRepository.findAll();
    }

    public Optional<Cab> getCabById(Long cabId) {
        return cabRepository.findById(cabId);
    }

    public void deleteCab(Long cabId) {
        cabRepository.deleteById(cabId);
    }
}
