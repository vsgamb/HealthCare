package org.healthcare.models.payment;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpiInstrument extends PaymentInstrument {

    @JsonProperty("vpa")
    public String vpa;

    public String getVpa() {
        return vpa;
    }

    public void setVpa(String vpa) {
        this.vpa = vpa;
    }
}
