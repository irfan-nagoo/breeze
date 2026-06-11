package com.example.breeze.object;

import com.example.breeze.constant.TestReportType;
import com.example.breeze.entity.BloodTestReport;
import com.example.breeze.entity.TestReport;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = BloodTestReportObject.class, name = "BLOOD_TEST_REPORT"),
        @JsonSubTypes.Type(value = Void.class, name = "URINE_TEST_REPORT")
})
@Getter
public abstract class TestReportObject {

    private final Long id;
    private final TestReportType type;
    private final String summary;

    public TestReport toTestReport() {
        return type == TestReportType.BLOOD_TEST_REPORT ? new BloodTestReport(id, summary) : null;
    }

}
