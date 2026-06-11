package com.example.breeze.entity;


import com.example.breeze.constant.PersonType;

public class Physician extends Person {
    public Physician(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.PHYSICIAN.name(), age, address);
    }
}
