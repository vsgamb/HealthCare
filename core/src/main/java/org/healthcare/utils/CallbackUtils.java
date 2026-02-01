package org.healthcare.utils;

import org.healthcare.models.TransactionStatus;
import org.healthcare.models.response.TransactionResponse;
import src.main.java.org.healthcare.models.request.CallbackTransactionRequest;

import java.util.Map;

public class CallbackUtils {

    public static CallbackTransactionRequest convert(Map<String, Object> payload) {
        CallbackTransactionRequest callbackTransactionRequest = new CallbackTransactionRequest();
        callbackTransactionRequest.setOrderId((String) payload.get("order_id"));
        callbackTransactionRequest.setGateway((String) payload.get("gateway"));
        callbackTransactionRequest.setStatus(convertTransactionStatus((payload)));
        return callbackTransactionRequest;
    }

    private static org.healthcare.models.TransactionStatus convertTransactionStatus(Map<String, Object> payload) {
        String status = ((String)payload.get("status")).toUpperCase();
        org.healthcare.models.TransactionStatus transactionStatus = TransactionStatus.UNKNOWN;
        switch (status) {
            case "SUCCESS":
                transactionStatus = TransactionStatus.SUCCESS;
                break;
            case "PENDING":
                transactionStatus = TransactionStatus.PENDING;
                break;
            case "FAILURE":
                transactionStatus = TransactionStatus.FAILURE;
                break;
            default:
        }

        return transactionStatus;
    }

//    public static org.healthcare.models.response.TransactionResponse convertToTransactionResponse(CallbackTransactionRequest callbackTransactionRequest) {
//        return new TransactionResponse.Builder()
//                .orderId(callbackTransactionRequest.getOrderId())
//                .status(callbackTransactionRequest.getStatus())
//                .gateway(callbackTransactionRequest.getGateway())
//                .build();
//    }
}
