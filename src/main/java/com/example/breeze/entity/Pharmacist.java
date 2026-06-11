package com.example.breeze.entity;


import com.example.breeze.constant.PersonType;

public class Pharmacist extends Person {
    public Pharmacist(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.PHARMACIST.name(), age, address);
    }
}
