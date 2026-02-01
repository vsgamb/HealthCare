package org.healthcare.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.dropwizard.Configuration;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

public class PaymentConfiguration extends Configuration {
    @Valid
    @NotNull
    @JsonProperty("gatewayConfiguration")
    private GatewayConfiguration gatewayConfiguration;


    @Valid
    @NotNull
    @JsonProperty("health")
    private GatewayHealthConfig gatewayHealthConfig;

    public PaymentConfiguration() {
    }

    public PaymentConfiguration(GatewayConfiguration gatewayConfiguration, GatewayHealthConfig gatewayHealthConfig) {
        this.gatewayConfiguration = gatewayConfiguration;
        this.gatewayHealthConfig = gatewayHealthConfig;
    }

    public GatewayConfiguration getGatewayConfiguration() {
        return gatewayConfiguration;
    }

    public GatewayHealthConfig getHealthConfig() {
        return gatewayHealthConfig;
    }
}
