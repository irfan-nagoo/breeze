package com.example.breeze.object;

import com.example.breeze.constant.PersonType;
import com.example.breeze.entity.Patient;
import com.example.breeze.entity.Person;
import com.example.breeze.entity.Physician;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = PatientObject.class, name = "PATIENT"),
        @JsonSubTypes.Type(value = PhysicianObject.class, name = "PHYSICIAN"),
        @JsonSubTypes.Type(value = LabTechnicianObject.class, name = "LAB_TECHNICIAN"),
        @JsonSubTypes.Type(value = PharmacistObject.class, name = "PHARMACIST")
})
@Getter
public abstract class PersonObject {

    private final Long id;
    private final String name;
    private final PersonType type;
    private final Integer age;
    private final String address;

    public Person toPerson() {
        return PersonType.PATIENT == type ?
                new Patient(id, name, age, address) : new Physician(id, name, age, address);
    }

}
