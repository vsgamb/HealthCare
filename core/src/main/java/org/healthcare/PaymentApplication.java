package org.healthcare;

import io.dropwizard.Application;
import io.dropwizard.setup.Environment;
import org.healthcare.config.PaymentConfiguration;
import org.healthcare.dao.InMemoryTransactionRepository;
import org.healthcare.dao.TransactionRepository;
import org.healthcare.exceptions.NoTransactionRepositoryFoundException;
import org.healthcare.gateway.PaymentGateway;
import org.healthcare.resources.PaymentResource;
import org.healthcare.router.PaymentGatewayRouter;
import org.healthcare.service.GatewayHealthService;
import org.healthcare.service.GatewayHealthServiceImpl;
import org.healthcare.service.PaymentService;
import org.healthcare.utils.GatewayUtils;

import java.util.Set;

public class PaymentApplication extends Application<PaymentConfiguration> {

    public static void main(String[] args) throws Exception {
        new PaymentApplication().run(args);
    }

    @Override
    public void run(PaymentConfiguration paymentConfiguration, Environment environment) throws Exception {
        GatewayHealthService gatewayHealthService = new GatewayHealthServiceImpl(paymentConfiguration.getHealthConfig());
        PaymentGatewayRouter router =
                new PaymentGatewayRouter(paymentConfiguration.getGatewayConfiguration(), gatewayHealthService);

        TransactionRepository repository = null;
        String repositoryFromEnv = System.getenv("healthCare.env");
        if(repositoryFromEnv == null || repositoryFromEnv.isEmpty() || repositoryFromEnv.equals("local")) {
            repository = new InMemoryTransactionRepository();
        } else {
            throw new NoTransactionRepositoryFoundException();
        }

        Set<PaymentGateway> gateways = GatewayUtils.getPredefinedConfiguredGateways(paymentConfiguration.getGatewayConfiguration().getGateways());

        PaymentService paymentService =
                new PaymentService(router, gateways, repository);

        environment.jersey().register(
                new PaymentResource(paymentService, gatewayHealthService)
        );
    }
}