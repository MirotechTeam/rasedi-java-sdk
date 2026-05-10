package com.rasedi.sdk.models;

import com.rasedi.sdk.enums.PaymentStatus;

/**
 * Represents a historical event or status change for a payment.
 */
public class PaymentHistoryItem {
    /** The reference code of the payment. */
    public String referenceCode;
    /** The status of the payment at this point in time. */
    public PaymentStatus status;
    /** The amount associated with this payment event. */
    public String amount;
    /** The gateway used for the payment. */
    public String gateway;
    /** The time the payment was paid. */
    public String paidAt;
    /** The payout amount. */
    public String payoutAmount;
    /** The service fee amount. */
    public String serviceFeeAmount;
    /** The gateway fee amount. */
    public String gatewayFeeAmount;
    /** The time the payment link expires. */
    public String expiresAt;
}
