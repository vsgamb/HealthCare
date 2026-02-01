package org.healthcare.exceptions;

public class NoTransactionFoundException extends RuntimeException {
    public NoTransactionFoundException(String orderId) {
        super("No Transactions found with "+ orderId);
    }
}
