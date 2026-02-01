package org.healthcare.service;

import org.healthcare.dao.TransactionRepository;
import org.healthcare.exceptions.NoTransactionFoundException;
import org.healthcare.gateway.PaymentGateway;
import org.healthcare.models.TransactionStatus;
import org.healthcare.models.response.TransactionResponse;
import org.healthcare.router.PaymentGatewayRouter;
import src.main.java.org.healthcare.models.request.CallbackTransactionRequest;

import java.time.Instant;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class PaymentService {

    private final PaymentGatewayRouter router;
    private final Map<String, PaymentGateway> gateways;
    private final TransactionRepository repository;

    public PaymentService(PaymentGatewayRouter router,
                          Set<PaymentGateway> gatewaySet,
                          TransactionRepository repository) {

        this.router = router;
        this.repository = repository;
        this.gateways = gatewaySet.stream()
                .collect(Collectors.toMap(PaymentGateway::getName, g -> g));
    }

    public org.healthcare.models.response.TransactionResponse initiate(org.healthcare.models.request.InitiateTransactionRequest initiateTransactionRequest) {
        String gateway = router.selectGateway();
        org.healthcare.models.response.TransactionResponse transactionResponse = new TransactionResponse.Builder()
                .orderId(initiateTransactionRequest.getOrderId())
                .amount(initiateTransactionRequest.getAmount())
                .transactionId(UUID.randomUUID().toString())
                .createdAt(Instant.now())
                .status(TransactionStatus.PENDING)
                .gateway(gateway)
                .build();

        repository.save(transactionResponse);
        gateways.get(gateway).initiate(transactionResponse);

        return transactionResponse;
    }

    public TransactionResponse updateStatus(CallbackTransactionRequest callbackTransactionRequest) {
        org.healthcare.models.response.TransactionResponse transactionResponse = repository.findLatestByOrderID(callbackTransactionRequest.getOrderId())
                .orElseThrow(() -> new NoTransactionFoundException(callbackTransactionRequest.getOrderId()));

        TransactionStatus status = TransactionStatus.SUCCESS.equals(callbackTransactionRequest.getStatus()) ? org.healthcare.models.TransactionStatus.SUCCESS : org.healthcare.models.TransactionStatus.FAILURE;
        org.healthcare.models.response.TransactionResponse newTransactionResponse = new TransactionResponse.Builder()
                .orderId(callbackTransactionRequest.getOrderId())
                .amount(transactionResponse.getAmount())
                .gateway(callbackTransactionRequest.getGateway())
                .transactionId(UUID.randomUUID().toString())
                .status(status)
                .createdAt(Instant.now())
                .build();

        // Updating the latest Gateway Response to Repository
        repository.save(newTransactionResponse);
        return newTransactionResponse;
    }
}