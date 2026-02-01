package org.healthcare.gateway;

import org.healthcare.models.response.TransactionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class CashFreeGateway implements PaymentGateway {
    private static final Logger log =
            LoggerFactory.getLogger(CashFreeGateway.class);

    @Override
    public String getName() {
        return "Cashfree";
    }

    @Override
    public void initiate(TransactionResponse transactionResponse) {

        // Mock behaviour – no external call
        log.info(
                "Initiating Cashfree payment | txnId={} | orderId={} | amount={}",
                transactionResponse.getTransactionId(),
                transactionResponse.getOrderId(),
                transactionResponse.getAmount()
        );

        // In real implementation:
        // 1. Map internal model -> Cashfree request
        // 2. Call Cashfree API
        // 3. Persist gateway reference id
    }
}
