package org.healthcare.gateway;

import org.healthcare.models.response.TransactionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PayUGateway implements PaymentGateway {
    private static final Logger log =
            LoggerFactory.getLogger(PayUGateway.class);

    @Override
    public String getName() {
        return "Payu";
    }

    @Override
    public void initiate(TransactionResponse transactionResponse) {

        // Mock behaviour – no external call
        log.info(
                "Initiating PayU payment | txnId={} | orderId={} | amount={}",
                transactionResponse.getTransactionId(),
                transactionResponse.getOrderId(),
                transactionResponse.getAmount()
        );

        // In real implementation:
        // 1. Build PayU-specific payload
        // 2. Sign request (hash)
        // 3. Call PayU endpoint
        // 4. Store PayU txn reference
    }
}
