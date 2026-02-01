package org.healthcare.router;

import org.healthcare.config.GatewayConfig;
import org.healthcare.config.GatewayConfiguration;
import org.healthcare.exceptions.NoHealthyAvailableGatewayException;
import org.healthcare.service.GatewayHealthService;
import org.healthcare.service.GatewayHealthServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.Random;

public class PaymentGatewayRouter {
    private static final Logger log =
            LoggerFactory.getLogger(PaymentGatewayRouter.class);

    private GatewayConfiguration gatewayConfiguration;
    private GatewayHealthService gatewayHealthService;
    private final Random random = new Random();

    protected Random getRandom() {
        return random;
    }

    public PaymentGatewayRouter(GatewayConfiguration gatewayConfiguration,
                                GatewayHealthService gatewayHealthService) {
        this.gatewayConfiguration = gatewayConfiguration;
        this.gatewayHealthService = gatewayHealthService;
    }

    public String selectGateway() {
        Map<String, GatewayConfig> gatewayConfigs = gatewayConfiguration.getGateways();

        List<String> unhealthyGateways =
                gatewayConfigs.keySet().stream()
                        .filter(gateway -> !gatewayHealthService.isHealthy(gateway))
                        .toList();

        if (!unhealthyGateways.isEmpty()) {
            log.warn("Unhealthy payment gateways excluded from routing: {}",
                    unhealthyGateways);
        }

        List<Map.Entry<String, GatewayConfig>> healthy =
                gatewayConfigs.entrySet()
                        .stream()
                        .filter(e -> gatewayHealthService.isHealthy(e.getKey()))
                        .toList();

        if (healthy.isEmpty()) {
            throw new NoHealthyAvailableGatewayException();
        }

        int totalWeight =
                healthy.stream().mapToInt(e -> e.getValue().getWeight()).sum();

        int randomNumber = getRandom().nextInt(totalWeight);
        int cumulative = 0;

        for (Map.Entry<String, GatewayConfig> entry : healthy) {
            cumulative += entry.getValue().getWeight();
            if (randomNumber < cumulative) {
                return entry.getKey();
            }
        }

        return healthy.get(0).getKey();
    }
}
