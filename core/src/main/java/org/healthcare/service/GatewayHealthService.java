package org.healthcare.service;

public interface GatewayHealthService {
    boolean isHealthy(String gateway);
    void recordResult(src.main.java.org.healthcare.models.request.CallbackTransactionRequest callbackTransactionRequest);
}
