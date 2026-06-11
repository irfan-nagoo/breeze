package com.example.breeze.request;

import com.example.breeze.object.PrescriptionObject;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class PrescriptionRequest {

    private final PrescriptionObject prescription;
}
