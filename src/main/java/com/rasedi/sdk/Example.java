package com.rasedi.sdk;

import com.rasedi.sdk.enums.Gateway;
import com.rasedi.sdk.models.ApiResponse;
import com.rasedi.sdk.models.CreatePaymentPayload;
import com.rasedi.sdk.models.PaymentResponseBody;

import java.util.Arrays;

public class Example {
    public static void main(String[] args) {
        String secretKey = "test_ipst4zIRsFCuePlfeLZ0xQZe9DJbMEOTL40ODKMiqDpbow";
        String privateKey = "-----BEGIN PRIVATE KEY-----\n" +
            "MC4CAQAwBQYDK2VwBCIEIGpUFWEwDxjxR3OtYv/5QhdIsrIt4pcCaoWLHskHf7gJ\n" +
            "-----END PRIVATE KEY-----";

        try {
            System.out.println("Initializing Client...");
            RasediClient client = new RasediClient(privateKey, secretKey);

            System.out.println("Creating Payment...");
            CreatePaymentPayload payload = new CreatePaymentPayload(
                "15000",
                "Java SDK Test",
                "Testing Java SDK",
                Arrays.asList(Gateway.CREDIT_CARD),
                "https://example.com/callback",
                "https://graceful-star-76.webhook.cool",
                true,
                true,
                false
            );

            ApiResponse<PaymentResponseBody> response = client.createPayment(payload);
            System.out.println("Payment Created: " + response.body.referenceCode);
            System.out.println("Payment URL: " + response.body.redirectUrl);
            System.out.println("Status: " + response.body.status);
            System.out.println("-----------------------------------");

            if (response.body.referenceCode != null) {
                System.out.println("Checking Status...");
                ApiResponse<PaymentResponseBody> status = client.getPaymentByReference(response.body.referenceCode);
                System.out.println("Current Status: " + status.body.status);

                System.out.println("Cancelling...");
                client.cancelPayment(response.body.referenceCode);
                System.out.println("Cancelled.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
