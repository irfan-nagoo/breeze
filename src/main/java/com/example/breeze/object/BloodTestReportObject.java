package com.example.breeze.object;

import com.example.breeze.constant.TestReportType;

public class BloodTestReportObject extends TestReportObject {

    public BloodTestReportObject(Long id, String summary) {
        super(id, TestReportType.BLOOD_TEST_REPORT, summary);
    }
}
