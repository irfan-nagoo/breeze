package com.example.breeze.object;


import com.example.breeze.constant.PrescriptionStatus;
import com.example.breeze.entity.Prescription;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Getter
@Setter
public class PrescriptionObject {

    private final Long id;
    private final PersonObject patient;
    private PersonObject assignee;
    private PrescriptionStatus status;
    private List<LabTestObject> prescribedLabTests;
    private List<DrugObject> prescriberDrugs;
    private List<CommentObject> comments;


    public Prescription toPrescription() {
        var prescription = new Prescription(id, patient.toPerson());
        prescription.setAssignee(assignee.toPerson());
        prescription.setStatus(status.name());
        prescription.setPrescribedLabTests(prescribedLabTests.stream()
                .map(LabTestObject::toLabTest)
                .collect(Collectors.toList()));
        prescription.setPrescriberDrugs(prescriberDrugs.stream()
                .map(DrugObject::toDrug)
                .collect(Collectors.toList()));
        prescription.setComments(comments.stream()
                .map(CommentObject::toComment)
                .collect(Collectors.toList()));
        return prescription;
    }

}
