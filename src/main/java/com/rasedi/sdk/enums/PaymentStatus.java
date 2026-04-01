package com.rasedi.sdk.enums;

/**
 * Represents the status of a payment.
 */
public enum PaymentStatus {
    /** Session timed out before completion */
    TIMED_OUT,
    /** Waiting for customer to complete payment */
    PENDING,
    /** Successfully paid */
    PAID,
    /** Manually canceled by the merchant or customer */
    CANCELED,
    /** Payment failed during processing */
    FAILED
}
