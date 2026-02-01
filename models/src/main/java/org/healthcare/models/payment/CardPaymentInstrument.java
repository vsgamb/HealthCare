package org.healthcare.models.payment;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CardPaymentInstrument extends org.healthcare.models.payment.PaymentInstrument {
    @JsonProperty("card_number")
    public String cardNumber;

    @JsonProperty("expiry")
    public String expiry;

    @JsonProperty("cvv")
    public String cvv;

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiry() {
        return expiry;
    }

    public void setExpiry(String expiry) {
        this.expiry = expiry;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
}
