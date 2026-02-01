package org.healthcare.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RazorpayGateway implements PaymentGateway {
    private static final Logger log =
            LoggerFactory.getLogger(RazorpayGateway.class);

    public String getName() { return "Razorpay"; }

    public void initiate(org.healthcare.models.response.TransactionResponse transactionResponse) {
        // Mock behaviour – no external call
        log.info(
                "Initiating Razorpay payment | txnId={} | orderId={} | amount={}",
                transactionResponse.getTransactionId(),
                transactionResponse.getOrderId(),
                transactionResponse.getAmount()
        );

        // In real implementation:
        // 1. Map internal model -> Razorpay request
        // 2. Call Razorpay API
        // 3. Persist gateway reference id
    }
}
