package com.rasedi.sdk.models;

import com.rasedi.sdk.enums.PaymentStatus;

public class PaymentHistoryItem {
    public String referenceCode;
    public PaymentStatus status;
    public String amount;
    public String gateway;
    public String paidAt;
    public String payoutAmount;
    public String serviceFeeAmount;
    public String gatewayFeeAmount;
    public String expiresAt;
}
