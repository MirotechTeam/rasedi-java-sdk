package com.rasedi.sdk.models;

import com.rasedi.sdk.enums.Gateway;
import java.util.List;

/**
 * Data model for creating a new payment request.
 */
public class CreatePaymentPayload {
    /** The amount to be paid (String representation of a number) */
    private String amount;
    /** The title of the payment session shown to the customer */
    private String title;
    /** A short description of the payment purpose */
    private String description;
    /** List of gateways allowed for this transaction */
    private List<Gateway> gateways;
    /** URL to redirect the customer after payment (browser) */
    private String redirectUrl;
    /** Server-to-server webhook URL for payment notifications */
    private String callbackUrl;
    /** If true, the system will collect the gateway fee from the customer */
    private boolean collectFeeFromCustomer;
    /** If true, the checkout page will ask for the customer's email */
    private boolean collectCustomerEmail;
    /** If true, the checkout page will ask for the customer's phone number */
    private boolean collectCustomerPhoneNumber;

    /**
     * Constructs a CreatePaymentPayload.
     * @param amount The payment amount.
     * @param title The title of the payment session.
     * @param description A short description.
     * @param gateways List of allowed gateways.
     * @param redirectUrl URL to redirect the customer.
     * @param callbackUrl Server-to-server webhook URL.
     * @param collectFeeFromCustomer If true, gateway fee collected from customer.
     * @param collectCustomerEmail If true, asks for customer's email.
     * @param collectCustomerPhoneNumber If true, asks for customer's phone number.
     */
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
