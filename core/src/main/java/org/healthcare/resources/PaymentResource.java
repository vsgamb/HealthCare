package org.healthcare.resources;

import io.swagger.annotations.Api;
import org.healthcare.models.request.InitiateTransactionRequest;
import org.healthcare.service.GatewayHealthService;
import org.healthcare.service.PaymentService;
import org.healthcare.utils.CallbackUtils;
import src.main.java.org.healthcare.models.request.CallbackTransactionRequest;

import javax.validation.Valid;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.Map;

@Path("/transactions")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Api(value = "/transactions", description = "Resource for Payment Gateway")
public class PaymentResource {
    private PaymentService paymentService;
    private GatewayHealthService gatewayHealthService;

    public PaymentResource(PaymentService paymentService, GatewayHealthService gatewayHealthService) {
        this.paymentService = paymentService;
        this.gatewayHealthService = gatewayHealthService;
    }

    @POST
    @Path("/initiate")
    public org.healthcare.models.response.TransactionResponse initiate(@Valid InitiateTransactionRequest initiateTransactionRequest) {
        return paymentService.initiate(initiateTransactionRequest);
    }

    @POST
    @Path("/callback")
    public org.healthcare.models.response.TransactionResponse callback(Map<String, Object> payload) {
        CallbackTransactionRequest callbackTransactionRequest = CallbackUtils.convert(payload);
        org.healthcare.models.response.TransactionResponse transactionResponse = paymentService.updateStatus(callbackTransactionRequest);
        gatewayHealthService.recordResult(callbackTransactionRequest);
        return transactionResponse;
    }
}
