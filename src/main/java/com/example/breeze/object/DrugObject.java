package com.example.breeze.object;

import com.example.breeze.entity.Drug;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class DrugObject {

    private final Long id;
    private final String name;
    private final String manufacturer;

    public Drug toDrug() {
        return new Drug(id, name, manufacturer);
    }
}
