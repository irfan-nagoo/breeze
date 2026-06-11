package com.example.breeze.entity;


import com.example.breeze.constant.PersonType;

public class LabTechnician extends Person {
    public LabTechnician(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.LAB_TECHNICIAN.name(), age, address);
    }
}
