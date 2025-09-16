package com.example.Olet.dto;

public class SuccessResponse<T> extends BaseResponse<T> {

    public SuccessResponse(T additionalInfo) {
        super("00", "SUCCESS", additionalInfo);
    }
}
