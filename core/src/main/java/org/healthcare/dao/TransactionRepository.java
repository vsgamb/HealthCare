package org.healthcare.dao;

import java.util.Optional;

public interface TransactionRepository {
    void save(org.healthcare.models.response.TransactionResponse transactionResponse);
    Optional<org.healthcare.models.response.TransactionResponse> findLatestByOrderID(String orderId);
}
