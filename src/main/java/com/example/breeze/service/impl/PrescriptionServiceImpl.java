package com.example.breeze.service.impl;

import com.example.breeze.object.CommentObject;
import com.example.breeze.repository.PrescriptionRepository;
import com.example.breeze.request.PrescriptionRequest;
import com.example.breeze.response.BaseResponse;
import com.example.breeze.response.PrescriptionResponse;
import com.example.breeze.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    @Override
    public PrescriptionResponse createPrescription(PrescriptionRequest prescriptionRequest) {

        var prescription = prescriptionRequest.getPrescription().toPrescription();
        prescription.processCreate();

        prescription = prescriptionRepository.save(prescription);

        return new PrescriptionResponse("SUCCESS",
                "Prescription successfully created",
                List.of(prescription.toPrescriptionObject()));
    }

    public PrescriptionResponse getPrescription(Long id) {

        var prescription = prescriptionRepository.findById(id);

        return new PrescriptionResponse("SUCCESS",
                "Prescription retrieved successfully",
                List.of(prescription.toPrescriptionObject()));
    }

    @Override
    public PrescriptionResponse updatePrescription(Long id, PrescriptionRequest prescriptionRequest) {

        var prescription = prescriptionRepository.findById(id);
        prescription.processUpdate(prescriptionRequest.getPrescription());

        prescription = prescriptionRepository.save(prescription);

        return new PrescriptionResponse("SUCCESS",
                "Prescription successfully updated",
                List.of(prescription.toPrescriptionObject()));
    }

    @Override
    public BaseResponse addComment(Long id, CommentObject comment) {

        var prescription = prescriptionRepository.findById(id);
        prescription.addComment(comment);

        prescriptionRepository.save(prescription);

        return new BaseResponse("SUCCESS",
                "Comment successfully added");
    }

    @Override
    public BaseResponse completePrescription(Long id, CommentObject commentObject) {

        var prescription = prescriptionRepository.findById(id);
        prescription.complete(commentObject);

        prescriptionRepository.save(prescription);

        return new BaseResponse("SUCCESS",
                "Prescription completed successfully");
    }
}
