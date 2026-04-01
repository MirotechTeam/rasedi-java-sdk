package com.rasedi.sdk.models;

import java.util.Map;

public class ApiResponse<T> {
    public T body;
    public Map<String, String> headers;
    public int statusCode;

    public ApiResponse(T body, Map<String, String> headers, int statusCode) {
        this.body = body;
        this.headers = headers;
        this.statusCode = statusCode;
    }
}
