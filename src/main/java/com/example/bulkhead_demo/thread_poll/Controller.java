package com.example.bulkhead_demo.thread_poll;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/thread-pool")
@RequiredArgsConstructor
@Slf4j
public class Controller {

    private final PaymentService paymentService;
    private final CommonService commonService;


    @GetMapping
    public ResponseEntity<String> hello() {

        return ResponseEntity.ok("Hello World");
    }


    @GetMapping("/payment")
    public String pay() {
        logThread("Controller - /payment");
        CompletableFuture<String> pay = paymentService.pay();

        return "payment";

    }

    @GetMapping("/common")
    public String common() {
        logThread("Controller - /info");
        CompletableFuture<String> common = commonService.common();

        return "common";
    }

    private void logThread(String location) {
        log.info("[{}] Thread: {}", location, Thread.currentThread().getName());
    }

}
