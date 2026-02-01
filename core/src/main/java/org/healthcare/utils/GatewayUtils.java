package org.healthcare.utils;

import org.healthcare.config.GatewayConfig;
import org.healthcare.gateway.CashFreeGateway;
import org.healthcare.gateway.PayUGateway;
import org.healthcare.gateway.PaymentGateway;
import org.healthcare.gateway.RazorpayGateway;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class GatewayUtils {

    public static Set<PaymentGateway> getPredefinedConfiguredGateways(Map<String, GatewayConfig> gateways) {
        Set<PaymentGateway> allGateways = Set.of(
                new RazorpayGateway(),
                new PayUGateway(),
                new CashFreeGateway()
        );

        return prepareRegisteredGateways(allGateways, gateways);
    }

    private static Set<PaymentGateway> prepareRegisteredGateways(Set<PaymentGateway> allGateways, Map<String, GatewayConfig> gatewayConfigs) {
        if (gatewayConfigs == null || gatewayConfigs.isEmpty()) {
            return Set.of();
        }

        // Normalize config keys
        Set<String> configuredGatewayNames =
                gatewayConfigs.keySet().stream()
                        .map(String::toLowerCase)
                        .collect(Collectors.toSet());

        // Pick only gateways which have config
        return allGateways.stream()
                .filter(gateway ->
                        configuredGatewayNames.contains(
                                gateway.getName().toLowerCase()
                        )
                )
                .collect(Collectors.toUnmodifiableSet());
    }
}
