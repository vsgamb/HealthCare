package org.healthcare.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class GatewayHealthConfig {
    @Min(1)
    @JsonProperty("defaultWindowSize")
    private int defaultWindowSize = 50;

    @Min(0)
    @Max(1)
    @JsonProperty("defaultFailureThreshold")
    private double defaultFailureThreshold = 0.10;

    @Min(1)
    @JsonProperty("defaultCooldownMinutes")
    private int defaultCooldownMinutes = 30;

    public GatewayHealthConfig() {
    }

    public GatewayHealthConfig(int defaultWindowSize, double defaultFailureThreshold, int defaultCooldownMinutes) {
        this.defaultWindowSize = defaultWindowSize;
        this.defaultFailureThreshold = defaultFailureThreshold;
        this.defaultCooldownMinutes = defaultCooldownMinutes;
    }

    public int getDefaultWindowSize() {
        return defaultWindowSize;
    }

    public double getDefaultFailureThreshold() {
        return defaultFailureThreshold;
    }

    public int getDefaultCooldownMinutes() {
        return defaultCooldownMinutes;
    }
}
