package com.rasedi.sdk;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.rasedi.sdk.models.ApiResponse;
import com.rasedi.sdk.models.CreatePaymentPayload;
import com.rasedi.sdk.models.PaymentResponseBody;
import okhttp3.*;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RasediClient {
    private static final String API_BASE_URL = "https://api.rasedi.com";
    private static final int UPSTREAM_VERSION = 1;

    private final Auth auth;
    private final OkHttpClient httpClient;
    private final Gson gson;
    private final boolean isTest;

    public RasediClient(String privateKey, String secretKey) {
        this.auth = new Auth(privateKey, secretKey);
        this.isTest = secretKey.contains("test");
        this.httpClient = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build();
        this.gson = new Gson();
    }

    private <T> ApiResponse<T> call(String path, String method, Object bodyObj, Class<T> responseClass) throws Exception {
        String env = isTest ? "test" : "live";
        String relativeUrl = "/v" + UPSTREAM_VERSION + "/payment/rest/" + env + path;
        String fullUrl = API_BASE_URL + relativeUrl;

        String signature = auth.makeSignature(method, relativeUrl);
        
        RequestBody body = null;
        if (bodyObj != null) {
            String json = gson.toJson(bodyObj);
            body = RequestBody.create(json, MediaType.parse("application/json"));
        } else if ("POST".equals(method) || "PATCH".equals(method)) {
             body = RequestBody.create("", MediaType.parse("application/json"));
        }

        Request.Builder requestBuilder = new Request.Builder()
            .url(fullUrl)
            .header("Content-Type", "application/json")
            .header("x-signature", signature)
            .header("x-id", auth.getKeyId());

        if ("GET".equals(method)) {
            requestBuilder.get();
        } else if ("POST".equals(method)) {
            requestBuilder.post(body);
        } else if ("PATCH".equals(method)) {
            requestBuilder.patch(body);
        }

        try (Response response = httpClient.newCall(requestBuilder.build()).execute()) {
            String responseString = response.body() != null ? response.body().string() : "";

            if (!response.isSuccessful()) {
                throw new IOException("Request failed: " + response.code() + " " + responseString);
            }

            T responseBody = gson.fromJson(responseString, responseClass);
            
            Map<String, String> headers = new HashMap<>();
            for (String name : response.headers().names()) {
                headers.put(name, response.header(name));
            }

            return new ApiResponse<>(responseBody, headers, response.code());
        }
    }

    public ApiResponse<PaymentResponseBody> createPayment(CreatePaymentPayload payload) throws Exception {
        return call("/create", "POST", payload, PaymentResponseBody.class);
    }

    public ApiResponse<PaymentResponseBody> getPaymentByReference(String referenceCode) throws Exception {
        return call("/status/" + referenceCode, "GET", null, PaymentResponseBody.class);
    }

    public ApiResponse<PaymentResponseBody> cancelPayment(String referenceCode) throws Exception {
        return call("/cancel/" + referenceCode, "PATCH", null, PaymentResponseBody.class);
    }
}
