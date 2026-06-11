package com.example.breeze.object;

import com.example.breeze.constant.LabTestType;
import lombok.Getter;

@Getter
public class BloodTestObject extends LabTestObject {

    public BloodTestObject(Long id, String title, PersonObject patientObject, TestReportObject report) {
        super(id, title, LabTestType.BLOOD_TEST, patientObject, report);
    }
}
