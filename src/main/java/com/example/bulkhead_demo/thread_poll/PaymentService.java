package com.example.bulkhead_demo.thread_poll;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class PaymentService {
    @Bulkhead(name = "paymentBulkhead", type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<String> pay() {
        logThread("PaymentService");
        simulateWork(300);
        return CompletableFuture.completedFuture("Payment done");
    }

    private void simulateWork(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    private void logThread(String location) {
        log.info("[{}] Thread: {}", location, Thread.currentThread().getName());
    }
}
