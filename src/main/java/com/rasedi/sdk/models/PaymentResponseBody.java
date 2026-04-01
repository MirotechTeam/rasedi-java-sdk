package com.rasedi.sdk.models;

import com.rasedi.sdk.enums.PaymentStatus;

public class PaymentResponseBody {
    public String referenceCode;
    public String amount;
    public String paidVia;
    public String paidAt;
    public String redirectUrl;
    public PaymentStatus status;
    public String payoutAmount;
}
