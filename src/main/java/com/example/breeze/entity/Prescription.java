package com.example.breeze.entity;


import com.example.breeze.constant.PersonType;
import com.example.breeze.constant.PrescriptionStatus;
import com.example.breeze.object.CommentObject;
import com.example.breeze.object.DrugObject;
import com.example.breeze.object.LabTestObject;
import com.example.breeze.object.PrescriptionObject;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Getter
@Setter
public class Prescription {

    private final Long id;
    private final Person patient;
    private Person assignee;
    private String status;
    private List<LabTest> prescribedLabTests;
    private List<Drug> prescriberDrugs;
    private List<Comment> comments;


    public void processCreate() {
        if (patient == null || (assignee != null
                && PersonType.PHYSICIAN != PersonType.valueOf(assignee.getType()))) {
            throw new IllegalArgumentException("New Prescription can only be created by the Physician");
        }
        status = PrescriptionStatus.CREATED.name();
    }


    public void processUpdate(PrescriptionObject prescriptionObject) {

        assignee = prescriptionObject.getAssignee().toPerson();
        status = switch (prescriptionObject.getAssignee().getType()) {
            case LAB_TECHNICIAN -> PrescriptionStatus.WITH_LAB_TECHNICIAN.name();
            case PHARMACIST -> PrescriptionStatus.WITH_PHARMACIST.name();
            case PHYSICIAN -> PrescriptionStatus.WITH_PHYSICIAN.name();
            default -> null;
        };

        prescribedLabTests = prescriptionObject.getPrescribedLabTests().stream()
                .map(LabTestObject::toLabTest)
                .collect(Collectors.toList());
        prescriberDrugs = prescriptionObject.getPrescriberDrugs().stream()
                .map(DrugObject::toDrug)
                .collect(Collectors.toList());
        comments = prescriptionObject.getComments().stream()
                .map(CommentObject::toComment)
                .collect(Collectors.toList());
    }

    public void addComment(CommentObject commentObject) {
        comments.add(commentObject.toComment());
    }

    public void complete(CommentObject commentObject) {
        status = PrescriptionStatus.COMPLETE.name();
        comments.add(commentObject.toComment());
    }

    public PrescriptionObject toPrescriptionObject() {
        var prescription = new PrescriptionObject(id, patient.toPersonObject());
        prescription.setAssignee(assignee.toPersonObject());
        prescription.setStatus(PrescriptionStatus.valueOf(status));
        prescription.setPrescribedLabTests(prescribedLabTests.stream()
                .map(LabTest::toLabTestObject)
                .collect(Collectors.toList()));
        prescription.setPrescriberDrugs(prescriberDrugs.stream()
                .map(Drug::toDrugObject)
                .collect(Collectors.toList()));
        prescription.setComments(comments.stream()
                .map(Comment::toCommentObject)
                .collect(Collectors.toList()));
        return prescription;
    }

}
