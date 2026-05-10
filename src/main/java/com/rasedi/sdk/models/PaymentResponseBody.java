package com.rasedi.sdk.models;

import com.rasedi.sdk.enums.PaymentStatus;

/**
 * Represents the response body for payment operations.
 */
public class PaymentResponseBody {
    /** Unique reference code for the payment */
    public String referenceCode;
    /** The amount to be paid */
    public String amount;
    /** The gateway name used for payment */
    public String paidVia;
    /** The timestamp of when the payment was completed */
    public String paidAt;
    /** The URL used to redirect the customer to the checkout page */
    public String redirectUrl;
    /** Current status of the payment */
    public PaymentStatus status;
    /** The amount to be paid out to the merchant */
    public String payoutAmount;
    /** The history of the payment */
    public java.util.List<PaymentHistoryItem> history;
}
