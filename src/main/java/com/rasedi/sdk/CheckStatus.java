package com.rasedi.sdk;

import com.rasedi.sdk.models.ApiResponse;
import com.rasedi.sdk.models.PaymentResponseBody;
import com.rasedi.sdk.models.PaymentHistoryItem;

/**
 * Example class to check the status of a specific payment.
 */
public class CheckStatus {
    /**
     * Main method to execute the CheckStatus example.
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

            String referenceCode = "9b8251fb-3fa9-46b4-9aeb-a00cd7d88750";
            
            // If the user passes an argument, use that instead
            if (args.length > 0) {
                referenceCode = args[0];
            }

            System.out.println("Checking Status for: " + referenceCode);
            ApiResponse<PaymentResponseBody> status = client.getPaymentByReference(referenceCode);
            
            System.out.println("Current Status: " + status.body.status);
            System.out.println("Amount: " + status.body.amount);
            
            System.out.println("\n--- History ---");
            if (status.body.history != null && !status.body.history.isEmpty()) {
                for (PaymentHistoryItem item : status.body.history) {
                    System.out.println("- Status: " + item.status + " | Gateway: " + item.gateway + " | Date: " + item.paidAt);
                }
            } else {
                System.out.println("No history found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
