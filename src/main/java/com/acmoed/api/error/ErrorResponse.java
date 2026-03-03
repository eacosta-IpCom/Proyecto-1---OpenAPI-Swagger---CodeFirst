package com.acmoed.api.error;

public class ErrorResponse {

    public String type;
    public String title;
    public int status;
    public String detail;
    public String instance;

    public ErrorResponse(String type, String title, int status, String detail, String instance) {
        this.type = type;
        this.title = title;
        this.status = status;
        this.detail = detail;
        this.instance = instance;
    }
}