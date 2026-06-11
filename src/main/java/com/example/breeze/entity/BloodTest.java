package com.example.breeze.entity;

import com.example.breeze.constant.LabTestType;
import lombok.Getter;

@Getter
public class BloodTest extends LabTest {

    public BloodTest(Long id, String title, Person patient, TestReport report) {
        super(id, title, LabTestType.BLOOD_TEST.name(), patient, report);
    }
}
