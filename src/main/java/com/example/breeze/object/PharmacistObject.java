package com.example.breeze.object;


import com.example.breeze.constant.PersonType;

public class PharmacistObject extends PersonObject {
    public PharmacistObject(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.PHARMACIST, age, address);
    }
}
