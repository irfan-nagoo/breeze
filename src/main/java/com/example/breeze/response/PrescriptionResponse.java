package com.example.breeze.response;


import com.example.breeze.object.PrescriptionObject;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PrescriptionResponse extends BaseResponse {

    private final List<PrescriptionObject> prescriptions;

    public PrescriptionResponse(String code, String message, List<PrescriptionObject> prescriptions) {
        super(code, message);
        this.prescriptions = prescriptions;
    }
}
