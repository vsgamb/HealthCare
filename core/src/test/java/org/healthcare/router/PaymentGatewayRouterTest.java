//package org.healthcare.router;
//
//import org.healthcare.config.GatewayConfig;
//import org.healthcare.config.GatewayConfiguration;
//import org.healthcare.exceptions.NoHealthyAvailableGatewayException;
//import org.junit.jupiter.api.Test;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class PaymentGatewayRouterTest {
//
//    @Test
//    void shouldSelectOnlyHealthyGateway() {
//        Map<String, GatewayConfig> gateways = new HashMap<>();
//        gateways.put("razorpay", new GatewayConfig(100));
//        GatewayConfiguration config = new GatewayConfiguration(gateways);
//
//        FakeGatewayHealthService healthService = new FakeGatewayHealthService();
//
//        PaymentGatewayRouter router =
//                new PaymentGatewayRouter(config, healthService);
//
//        String selected = router.selectGateway();
//
//        assertEquals("razorpay", selected);
//    }
//
//    @Test
//    void shouldExcludeUnhealthyGateways() {
//        Map<String, GatewayConfig> gateways = new HashMap<>();
//        gateways.put("razorpay", new GatewayConfig(50));
//        gateways.put("payu", new GatewayConfig(50));
//        GatewayConfiguration config = new GatewayConfiguration(gateways);
//
//        FakeGatewayHealthService healthService = new FakeGatewayHealthService();
//        healthService.markUnhealthy("razorpay");
//
//        PaymentGatewayRouter router =
//                new PaymentGatewayRouter(config, healthService);
//
//        String selected = router.selectGateway();
//
//        assertEquals("payu", selected);
//    }
//
//    @Test
//    void shouldThrowExceptionWhenNoHealthyGateway() {
//        Map<String, GatewayConfig> gateways = new HashMap<>();
//        gateways.put("razorpay", new GatewayConfig(50));
//        gateways.put("payu", new GatewayConfig(50));
//        GatewayConfiguration config = new GatewayConfiguration(gateways);
//
//        FakeGatewayHealthService healthService = new FakeGatewayHealthService();
//        healthService.markUnhealthy("razorpay");
//        healthService.markUnhealthy("payu");
//
//        PaymentGatewayRouter router =
//                new PaymentGatewayRouter(config, healthService);
//
//        assertThrows(NoHealthyAvailableGatewayException.class,
//                router::selectGateway);
//    }
//
//    @Test
//    void shouldSelectGatewayBasedOnWeight() {
//        Map<String, GatewayConfig> gateways = new HashMap<>();
//        gateways.put("razorpay", new GatewayConfig(70));
//        gateways.put("payu", new GatewayConfig(30));
//        GatewayConfiguration config = new GatewayConfiguration(gateways);
//
//        FakeGatewayHealthService healthService = new FakeGatewayHealthService();
//
//        // random = 10 → razorpay
//        PaymentGatewayRouter router =
//                new TestablePaymentGatewayRouter(
//                        config,
//                        healthService,
//                        10
//                );
//
//        String selected = router.selectGateway();
//
//        assertEquals("razorpay", selected);
//    }
//}
