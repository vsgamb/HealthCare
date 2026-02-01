package src.main.java.org.healthcare.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.healthcare.models.TransactionStatus;

public class CallbackTransactionRequest {
    @JsonProperty("order_id")
    private String orderId;

    @JsonProperty("status")
    private org.healthcare.models.TransactionStatus status;

    @JsonProperty("gateway")
    private String gateway;

    @JsonProperty("reason")
    private String reason;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
