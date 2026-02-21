package com.agent.ai.poc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentService {
    public double processPayment(double amount) {
        log.info(
                "Processing payment of amount: {}", amount
        );
        try{
            return calculateDiscount(amount);
        } catch (Exception e) {
            log.error("Error processing payment: {}", e.getMessage());
            throw new RuntimeException("Payment processing failed");
        }
    }

    private double calculateDiscount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        return 100 / amount;
    }
}
