package org.healthcare.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.Map;

public class GatewayConfiguration {
    @Valid
    @NotNull
    @JsonProperty("gateways")
    private Map<String, GatewayConfig> gateways;

    public GatewayConfiguration() {
    }

    public GatewayConfiguration(Map<String, GatewayConfig> gateways) {
        this.gateways = gateways;
    }

    public Map<String, GatewayConfig> getGateways() {
        return gateways;
    }
}
