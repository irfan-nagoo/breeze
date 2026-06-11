package com.example.breeze.object;


import com.example.breeze.constant.PersonType;

public class LabTechnicianObject extends PersonObject {
    public LabTechnicianObject(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.LAB_TECHNICIAN, age, address);
    }
}
