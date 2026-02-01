package org.healthcare.exceptions;

public class NoTransactionRepositoryFoundException extends RuntimeException {
    public NoTransactionRepositoryFoundException() {
        super("No Transaction Repository Found. Please configure!!");
    }
}
