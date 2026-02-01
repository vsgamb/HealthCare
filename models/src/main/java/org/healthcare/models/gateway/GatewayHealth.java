package src.main.java.org.healthcare.models.gateway;

import java.time.Duration;
import java.time.Instant;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

public class GatewayHealth {
    private final ConcurrentLinkedDeque<Boolean> results =
            new ConcurrentLinkedDeque<>();

    private final AtomicInteger failureCount = new AtomicInteger(0);

    private volatile Instant unhealthyUntil;

    public boolean isHealthy() {
        return unhealthyUntil == null ||
                Instant.now().isAfter(unhealthyUntil);
    }

    public void record(boolean success,
                       int windowSize,
                       double failureThreshold,
                       Duration cooldown) {

        results.addLast(success);
        if (!success) {
            failureCount.incrementAndGet();
        }

        // Trim window
        while (results.size() > windowSize) {
            Boolean removed = results.pollFirst();
            if (removed != null && !removed) {
                failureCount.decrementAndGet();
            }
        }

        int total = results.size();
        if (total == 0) {
            return;
        }

        double failureRate =
                (double) failureCount.get() / total;

        if (failureRate > failureThreshold) {
            unhealthyUntil = Instant.now().plus(cooldown);
        }
    }
}
