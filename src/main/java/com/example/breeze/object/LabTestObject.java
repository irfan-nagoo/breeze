package com.example.breeze.object;

import com.example.breeze.constant.LabTestType;
import com.example.breeze.entity.BloodTest;
import com.example.breeze.entity.LabTest;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = BloodTestObject.class, name = "BLOOD_TEST"),
        @JsonSubTypes.Type(value = Void.class, name = "URINE_TEST")
})
@Getter
@Setter
public abstract class LabTestObject {

    private final Long id;
    private final String title;
    private final LabTestType type;
    private final PersonObject patientObject;
    private final TestReportObject report;

    public LabTest toLabTest() {
        return type == LabTestType.BLOOD_TEST ?
                new BloodTest(id, title, patientObject.toPerson(), report.toTestReport()) : null;
    }

}

