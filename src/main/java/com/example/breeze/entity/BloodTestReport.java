package com.example.breeze.entity;

import com.example.breeze.constant.TestReportType;

public class BloodTestReport extends TestReport {

    public BloodTestReport(Long id, String summary) {
        super(id, TestReportType.BLOOD_TEST_REPORT.name(), summary);
    }
}
