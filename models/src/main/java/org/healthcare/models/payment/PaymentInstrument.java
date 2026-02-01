package org.healthcare.models.payment;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = org.healthcare.models.payment.CardPaymentInstrument.class, name = "card"),
        @JsonSubTypes.Type(value = org.healthcare.models.payment.UpiInstrument.class, name = "upi")
})
public abstract class PaymentInstrument {
    @JsonProperty("type")
    protected String type;

    public String getType() {
        return type;
    }
}
