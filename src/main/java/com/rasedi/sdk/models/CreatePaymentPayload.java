package com.rasedi.sdk.models;

import com.rasedi.sdk.enums.Gateway;
import java.util.List;

public class CreatePaymentPayload {
    private String amount;
    private String title;
    private String description;
    private List<Gateway> gateways;
    private String redirectUrl;
    private String callbackUrl;
    private boolean collectFeeFromCustomer;
    private boolean collectCustomerEmail;
    private boolean collectCustomerPhoneNumber;

    public CreatePaymentPayload(String amount, String title, String description, List<Gateway> gateways, String redirectUrl, String callbackUrl, boolean collectFeeFromCustomer, boolean collectCustomerEmail, boolean collectCustomerPhoneNumber) {
        this.amount = amount;
        this.title = title;
        this.description = description;
        this.gateways = gateways;
        this.redirectUrl = redirectUrl;
        this.callbackUrl = callbackUrl;
        this.collectFeeFromCustomer = collectFeeFromCustomer;
        this.collectCustomerEmail = collectCustomerEmail;
        this.collectCustomerPhoneNumber = collectCustomerPhoneNumber;
    }

    // Getters if needed, Gson uses fields directly mostly or accessors
}
