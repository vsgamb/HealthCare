//package org.healthcare.router;
//
//import org.healthcare.service.GatewayHealthService;
//
//import java.util.HashSet;
//import java.util.Set;
//
//class FakeGatewayHealthService implements GatewayHealthService {
//
//    private final Set<String> unhealthyGateways = new HashSet<>();
//
//    public void markUnhealthy(String gateway) {
//        unhealthyGateways.add(gateway);
//    }
//
//    @Override
//    public boolean isHealthy(String gateway) {
//        return !unhealthyGateways.contains(gateway);
//    }
//
//    @Override
//    public void recordResult(src.main.java.org.healthcare.models.request.CallbackTransactionRequest request) {
//        // no-op for router tests
//    }
//}
