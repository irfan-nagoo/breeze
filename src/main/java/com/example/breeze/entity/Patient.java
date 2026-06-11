package com.example.breeze.entity;

import com.example.breeze.constant.PersonType;

public class Patient extends Person {

    public Patient(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.PATIENT.name(), age, address);
    }
}
