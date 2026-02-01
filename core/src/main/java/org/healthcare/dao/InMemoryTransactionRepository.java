package org.healthcare.dao;

import org.healthcare.models.response.TransactionResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryTransactionRepository implements TransactionRepository {

    private final Map<String, List<TransactionResponse>> store = new ConcurrentHashMap<>();

    public void save(TransactionResponse txn) {
        store.computeIfAbsent(txn.getOrderId(), k -> new ArrayList<>()).add(txn);
    }

    public Optional<TransactionResponse> findLatestByOrderID(String orderId) {
        List<TransactionResponse> transactionResponseList = store.get(orderId);
        if (transactionResponseList == null || transactionResponseList.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(transactionResponseList.getLast());
    }
}
