package com.example.reservationsystem.data.model;

public class QwenError {
    private String message;
    private String type;
    private String code;

    public QwenError() {}

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}
