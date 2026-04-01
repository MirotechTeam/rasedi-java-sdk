package com.rasedi.sdk.models;

import java.util.Map;

/**
 * Generic wrapper for API responses.
 * @param <T> The type of the response body.
 */
public class ApiResponse<T> {
    /** The deserialized response body */
    public T body;
    /** HTTP response headers */
    public Map<String, String> headers;
    /** HTTP response status code */
    public int statusCode;

    /**
     * Constructs an ApiResponse.
     * @param body The response body.
     * @param headers The response headers.
     * @param statusCode The status code.
     */
    public ApiResponse(T body, Map<String, String> headers, int statusCode) {
        this.body = body;
        this.headers = headers;
        this.statusCode = statusCode;
    }
}
