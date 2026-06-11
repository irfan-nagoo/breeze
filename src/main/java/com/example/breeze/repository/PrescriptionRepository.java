package com.example.breeze.repository;

import com.example.breeze.entity.Prescription;

public interface PrescriptionRepository {

    Prescription save(Prescription prescription);

    Prescription findById(Long id);
}
