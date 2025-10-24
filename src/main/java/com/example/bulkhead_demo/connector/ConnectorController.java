package com.example.bulkhead_demo.connector;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/connector")
@RequiredArgsConstructor
@Slf4j
public class ConnectorController {

    private final ConnectorPaymentService paymentService;
    private final ConnectorCommonService commonService;


    @GetMapping
    public ResponseEntity<String> hello() {

        return ResponseEntity.ok("Hello World");
    }


    @GetMapping("/payment")
    public String pay() {
        logThread("Controller - /payment");

        return paymentService.pay();

    }

    @GetMapping("/common")
    public String common() {
        logThread("Controller - /info");
        return commonService.common();

    }

    private void logThread(String location) {
        log.info("[{}] Thread: {}", location, Thread.currentThread().getName());
    }

}
