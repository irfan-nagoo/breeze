package com.example.breeze.web;


import com.example.breeze.object.CommentObject;
import com.example.breeze.request.PrescriptionRequest;
import com.example.breeze.response.BaseResponse;
import com.example.breeze.response.PrescriptionResponse;
import com.example.breeze.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {


    private final PrescriptionService prescriptionService;

    @PostMapping
    public PrescriptionResponse create(@RequestBody PrescriptionRequest prescriptionRequest) {
        return prescriptionService.createPrescription(prescriptionRequest);
    }

    @GetMapping("/{id}")
    public PrescriptionResponse create(@PathVariable("id") Long id) {
        return prescriptionService.getPrescription(id);
    }

    @PutMapping("/{id}")
    public PrescriptionResponse update(@PathVariable("id") Long id,
                                       @RequestBody PrescriptionRequest prescriptionRequest) {
        return prescriptionService.updatePrescription(id, prescriptionRequest);
    }


    @PutMapping("/{id}/add-comment")
    public BaseResponse addComment(@PathVariable("id") Long id,
                                   @RequestBody CommentObject commentObject) {
        return prescriptionService.addComment(id, commentObject);
    }

    @PutMapping("/{id}/complete")
    public BaseResponse completePrescription(@PathVariable("id") Long id,
                                             @RequestBody CommentObject commentObject) {
        return prescriptionService.completePrescription(id, commentObject);
    }


}
