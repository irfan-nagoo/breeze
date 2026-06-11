package com.example.breeze.repository.impl;

import com.example.breeze.entity.Prescription;
import com.example.breeze.repository.PrescriptionRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InMemoryDataStore implements PrescriptionRepository {

    private static final Map<Long, Prescription> DATA_STORE = new HashMap<>();

    @Override
    public Prescription save(Prescription prescription) {
        DATA_STORE.put(prescription.getId(), prescription);
        return prescription;
    }

    @Override
    public Prescription findById(Long id) {
        return DATA_STORE.get(id);
    }
}
