package com.rasedi.sdk

import com.rasedi.sdk.enums.Gateway
import com.rasedi.sdk.enums.PaymentStatus
import com.rasedi.sdk.models.CreatePaymentPayload

fun main() {
    val secretKey = "test_ipst4zIRsFCuePlfeLZ0xQZe9DJbMEOTL40ODKMiqDpbow"
    val privateKey = "-----BEGIN PRIVATE KEY-----\n" +
            "MC4CAQAwBQYDK2VwBCIEIGpUFWEwDxjxR3OtYv/5QhdIsrIt4pcCaoWLHskHf7gJ\n" +
            "-----END PRIVATE KEY-----"

    try {
        println("Initializing Kotlin Client...")
        val client = RasediClient(privateKey, secretKey)

        println("Creating Payment via Kotlin SDK...")
        val payload = CreatePaymentPayload(
            "25000",
            "Kotlin SDK Test",
            "Testing Rasedi SDK with Kotlin",
            listOf(Gateway.ZAIN, Gateway.CREDIT_CARD),
            "https://example.com/callback",
            "https://graceful-star-76.webhook.cool",
            true,
            true,
            false
        )

        val response = client.createPayment(payload)
        
        if (response.statusCode == 200 || response.statusCode == 201) {
            println("Payment Created Successfully!")
            println("Reference: ${response.body.referenceCode}")
            println("Payment URL: ${response.body.redirectUrl}")
            println("Status: ${response.body.status}")
            
            println("-----------------------------------")
            println("Checking Status...")
            val statusResp = client.getPaymentByReference(response.body.referenceCode)
            println("Current Status: ${statusResp.body.status}")
        } else {
            println("Failed to create payment. Status: ${response.statusCode}")
        }

    } catch (e: Exception) {
        e.printStackTrace()
    }
}
