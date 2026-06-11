package com.example.breeze.entity;

import com.example.breeze.constant.PersonType;
import com.example.breeze.object.PatientObject;
import com.example.breeze.object.PersonObject;
import com.example.breeze.object.PhysicianObject;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public abstract class Person {

    private final Long id;
    private final String name;
    private final String type;
    private final Integer age;
    private final String address;

    public PersonObject toPersonObject() {
        return PersonType.PATIENT.name().equalsIgnoreCase(type) ?
                new PatientObject(id, name, age, address) : new PhysicianObject(id, name, age, address);
    }
}
