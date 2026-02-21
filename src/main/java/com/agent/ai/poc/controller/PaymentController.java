package com.agent.ai.poc.controller;

import com.agent.ai.poc.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;
    @GetMapping("/pay")
    public String pay(@RequestParam double amount) {
        paymentService.processPayment(amount);
        return "Payment processed";
    }
}
