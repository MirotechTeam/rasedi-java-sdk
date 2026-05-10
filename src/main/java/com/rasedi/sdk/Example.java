package com.rasedi.sdk;

import com.rasedi.sdk.enums.Gateway;
import com.rasedi.sdk.models.ApiResponse;
import com.rasedi.sdk.models.CreatePaymentPayload;
import com.rasedi.sdk.models.PaymentResponseBody;

import java.util.Arrays;

/**
 * An example demonstrating how to use the Rasedi SDK to create, check, and cancel a payment.
 */
public class Example {
    /**
     * Main method to execute the Example logic.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        String secretKey = "test_ipstL5F_aIv8UTU6WUO-T1oQIF--iVPbL95ejIgplGE1eA";
        String privateKey = "-----BEGIN PRIVATE KEY-----\n" +
            "MC4CAQAwBQYDK2VwBCIEIHDIh1JGYTYGVyYn05GgKycVchI/lCU3GjelOVw4f6GX\n" +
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
