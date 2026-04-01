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

/**
 * The main client for interacting with the Rasedi Payment Gateway API.
 * Provides methods for creating payments, checking status, and canceling payments.
 */
public class RasediClient {
    private static final String API_BASE_URL = "https://api.rasedi.com";
    private static final int UPSTREAM_VERSION = 1;

    private final Auth auth;
    private final OkHttpClient httpClient;
    private final Gson gson;
    private final boolean isTest;

    /**
     * Initializes the RasediClient with the provided credentials.
     * @param privateKey The Ed25519 private key in PKCS8 format.
     * @param secretKey The Rasedi secret key (starts with 'live_' or 'test_').
     */
    public RasediClient(String privateKey, String secretKey) {
     auth = new Auth(privateKey, secretKey);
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

    /**
     * Creates a new payment request.
     * @param payload The payment details including amount, gateways, and callback URLs.
     * @return ApiResponse containing the created payment details and URL.
     * @throws Exception If the request fails or signature cannot be generated.
     */
    public ApiResponse<PaymentResponseBody> createPayment(CreatePaymentPayload payload) throws Exception {
        return call("/create", "POST", payload, PaymentResponseBody.class);
    }

    /**
     * Retrieves the status of a payment by its reference code.
     * @param referenceCode The unique reference code of the payment.
     * @return ApiResponse containing the current payment status.
     * @throws Exception If the request fails.
     */
    public ApiResponse<PaymentResponseBody> getPaymentByReference(String referenceCode) throws Exception {
        return call("/status/" + referenceCode, "GET", null, PaymentResponseBody.class);
    }

    /**
     * Cancels an existing payment request.
     * @param referenceCode The unique reference code of the payment to cancel.
     * @return ApiResponse containing the result of the cancellation.
     * @throws Exception If the request fails.
     */
    public ApiResponse<PaymentResponseBody> cancelPayment(String referenceCode) throws Exception {
        return call("/cancel/" + referenceCode, "PATCH", null, PaymentResponseBody.class);
    }
}
