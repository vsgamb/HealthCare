package org.healthcare.gateway;

public interface PaymentGateway {
    String getName();
    void initiate(org.healthcare.models.response.TransactionResponse transaction);
}
