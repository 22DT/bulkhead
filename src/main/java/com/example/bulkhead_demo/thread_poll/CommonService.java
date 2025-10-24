package com.example.bulkhead_demo.thread_poll;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class CommonService {
    @Bulkhead(name = "defaultBulkhead", type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<String> common() {
        logThread("CommonService");
        simulateWork(200);
        return CompletableFuture.completedFuture("Common logic done");
    }

    private void simulateWork(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    private void logThread(String location) {
        log.info("[{}] Thread: {}", location, Thread.currentThread().getName());
    }
}
