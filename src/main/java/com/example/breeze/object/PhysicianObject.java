package com.example.breeze.object;


import com.example.breeze.constant.PersonType;

public class PhysicianObject extends PersonObject {
    public PhysicianObject(Long id, String name, Integer age, String address) {
        super(id, name, PersonType.PHYSICIAN, age, address);
    }
}
