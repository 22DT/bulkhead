package com.example.bulkhead_demo.connector;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ConnectorPaymentService {

    public String pay() {
        logThread("PaymentService");
        log.info("[pay][simulateWork][before]");
        simulateWork(10000);
        log.info("[pay][simulateWork][after]");
        return "Payment done";
    }

    private void simulateWork(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    private void logThread(String location) {
        log.info("[{}] Thread: {}", location, Thread.currentThread().getName());
    }
}
