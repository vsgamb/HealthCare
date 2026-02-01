//package org.healthcare.router;
//
//import org.healthcare.config.GatewayConfiguration;
//import org.healthcare.service.GatewayHealthService;
//
//import java.util.Random;
//
//class TestablePaymentGatewayRouter extends PaymentGatewayRouter {
//
//    private final Random testRandom;
//
//    TestablePaymentGatewayRouter(GatewayConfiguration config,
//                                 GatewayHealthService healthService,
//                                 int fixedRandomValue) {
//        super(config, healthService);
//        this.testRandom = new Random() {
//            @Override
//            public int nextInt(int bound) {
//                return fixedRandomValue;
//            }
//        };
//    }
//
//    @Override
//    protected Random getRandom() {
//        return testRandom;
//    }
//}
