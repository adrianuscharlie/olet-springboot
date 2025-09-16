package com.example.Olet.dto;

public class ErrorResponse extends BaseResponse<Object> {

    public ErrorResponse(String responseCode, String responseMessage) {
        super(responseCode, responseMessage, null);
    }

    public ErrorResponse(String responseCode, String responseMessage, Object additionalInfo) {
        super(responseCode, responseMessage, additionalInfo);
    }
}
