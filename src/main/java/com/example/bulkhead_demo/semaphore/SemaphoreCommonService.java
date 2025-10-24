package com.example.bulkhead_demo.semaphore;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SemaphoreCommonService {

    @Bulkhead(name = "defaultBulkhead", type = Bulkhead.Type.SEMAPHORE)
    public String common() {
        logThread("CommonService");
        simulateWork(200);
        return "Common logic done";
    }

    private void simulateWork(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    private void logThread(String location) {
        log.info("[{}] Thread: {}", location, Thread.currentThread().getName());
    }
}
