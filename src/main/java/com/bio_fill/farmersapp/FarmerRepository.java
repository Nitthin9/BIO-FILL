package com.bio_fill.farmersapp;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FarmerRepository {

    // In-memory store
    private final List<Farmer> farmers = new ArrayList<>();

    public void save(Farmer farmer) {
        farmers.add(farmer);
    }

    public Farmer findByPhone(String phone) {
        return farmers.stream()
                .filter(f -> f.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
    }

    public List<Farmer> findAll() {
        return farmers;

    }
}
