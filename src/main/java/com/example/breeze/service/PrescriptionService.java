package com.example.breeze.service;

import com.example.breeze.object.CommentObject;
import com.example.breeze.request.PrescriptionRequest;
import com.example.breeze.response.BaseResponse;
import com.example.breeze.response.PrescriptionResponse;

public interface PrescriptionService {

    PrescriptionResponse createPrescription(PrescriptionRequest prescriptionRequest);

    PrescriptionResponse getPrescription(Long id);

    PrescriptionResponse updatePrescription(Long id, PrescriptionRequest prescriptionRequest);

    BaseResponse addComment(Long id, CommentObject comment);

    BaseResponse completePrescription(Long id, CommentObject commentObject);
}
