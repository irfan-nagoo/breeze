package com.example.breeze.response;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class BaseResponse {

    private final String code;
    private final String message;
}
