package org.healthcare.service;

import org.healthcare.config.GatewayHealthConfig;
import org.healthcare.models.TransactionStatus;
import src.main.java.org.healthcare.models.gateway.GatewayHealth;
import src.main.java.org.healthcare.models.request.CallbackTransactionRequest;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GatewayHealthServiceImpl implements GatewayHealthService {

    private static int windowSize;
    private static double failureThreshold;
    private static Duration cooldown;

    public GatewayHealthServiceImpl(GatewayHealthConfig gatewayHealthConfig) {
        windowSize = gatewayHealthConfig.getDefaultWindowSize();
        failureThreshold = gatewayHealthConfig.getDefaultFailureThreshold();
        cooldown = Duration.ofMinutes(gatewayHealthConfig.getDefaultCooldownMinutes());
    }

    private final Map<String, GatewayHealth> healthMap = new ConcurrentHashMap<>();

    public boolean isHealthy(String gateway) {
        return healthMap.getOrDefault(gateway, new GatewayHealth()).isHealthy();
    }

    public void recordResult(CallbackTransactionRequest callbackTransactionRequest) {
        GatewayHealth health =
                healthMap.computeIfAbsent(callbackTransactionRequest.getGateway(), g -> new GatewayHealth());
        boolean success = TransactionStatus.SUCCESS.equals(callbackTransactionRequest.getStatus());

        health.record(success, windowSize, failureThreshold, cooldown);
    }
}