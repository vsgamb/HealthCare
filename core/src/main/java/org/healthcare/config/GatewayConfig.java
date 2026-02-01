package org.healthcare.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.Min;

public class GatewayConfig {

    @Min(1)
    @JsonProperty("weight")
    public int weight;

    public GatewayConfig() {
    }

    public GatewayConfig(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}
