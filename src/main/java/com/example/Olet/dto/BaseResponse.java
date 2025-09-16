package com.example.Olet.dto;

public class BaseResponse<T> {
    private String responseCode;
    private String responseMessage;
    private T additionalInfo;

    public BaseResponse(String responseCode, String responseMessage, T additionalInfo) {
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
        this.additionalInfo = additionalInfo;
    }

    // Getters & Setters
    public String getResponseCode() { return responseCode; }
    public void setResponseCode(String responseCode) { this.responseCode = responseCode; }

    public String getResponseMessage() { return responseMessage; }
    public void setResponseMessage(String responseMessage) { this.responseMessage = responseMessage; }

    public T getAdditionalInfo() { return additionalInfo; }
    public void setAdditionalInfo(T additionalInfo) { this.additionalInfo = additionalInfo; }
}
