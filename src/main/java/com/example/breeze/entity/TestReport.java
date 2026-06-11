package com.example.breeze.entity;

import com.example.breeze.constant.TestReportType;
import com.example.breeze.object.BloodTestReportObject;
import com.example.breeze.object.TestReportObject;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class TestReport {

    private final Long id;
    private final String type;
    private final String summary;

    public TestReportObject toTestReportObject() {
        return TestReportType.BLOOD_TEST_REPORT.name().equalsIgnoreCase(type) ? new BloodTestReportObject(id, summary) : null;
    }

}
