package com.example.breeze.entity;

import com.example.breeze.object.DrugObject;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Drug {

    private final Long id;
    private final String name;
    private final String manufacturer;

    public DrugObject toDrugObject() {
        return new DrugObject(id, name, manufacturer);
    }
}
