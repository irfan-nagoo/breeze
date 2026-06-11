package com.example.breeze.entity;

import com.example.breeze.constant.LabTestType;
import com.example.breeze.object.BloodTestObject;
import com.example.breeze.object.LabTestObject;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class LabTest {

    private final Long id;
    private final String title;
    private final String type;
    private final Person patient;
    private final TestReport report;

    public LabTestObject toLabTestObject() {
        return LabTestType.BLOOD_TEST.name().equalsIgnoreCase(type) ?
                new BloodTestObject(id, title, patient.toPersonObject(), report.toTestReportObject()) : null;
    }
}
