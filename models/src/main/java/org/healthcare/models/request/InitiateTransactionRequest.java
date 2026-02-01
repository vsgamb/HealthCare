package org.healthcare.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.healthcare.models.payment.PaymentInstrument;

public class InitiateTransactionRequest {
    @JsonProperty("order_id")
    public String orderId;

    @JsonProperty("amount")
    public double amount;

    @JsonProperty("payment_instrument")
    public PaymentInstrument paymentInstrument;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentInstrument getPaymentInstrument() {
        return paymentInstrument;
    }

    public void setPaymentInstrument(PaymentInstrument paymentInstrument) {
        this.paymentInstrument = paymentInstrument;
    }
}
