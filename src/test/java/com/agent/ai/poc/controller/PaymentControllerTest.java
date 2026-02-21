package com.agent.ai.poc.controller;

import com.agent.ai.poc.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class PaymentControllerTest {

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private PaymentController paymentController;

    @Test
    void processesPaymentAndReturnsSuccessMessageForPositiveAmount() {
        double amount = 123.45;

        String result = paymentController.pay(amount);

        Assertions.assertEquals("Payment processed", result);
        verify(paymentService, times(1)).processPayment(amount);
    }

    @Test
    void processesPaymentAndReturnsSuccessMessageForZeroAmount() {
        double amount = 0.0;

        String result = paymentController.pay(amount);

        Assertions.assertEquals("Payment processed", result);
        verify(paymentService, times(1)).processPayment(amount);
    }

    @Test
    void processesPaymentAndReturnsSuccessMessageForNegativeAmount() {
        double amount = -50.0;

        String result = paymentController.pay(amount);

        Assertions.assertEquals("Payment processed", result);
        verify(paymentService, times(1)).processPayment(amount);
    }

    @Test
    void propagatesExceptionWhenPaymentServiceFails() {
        double amount = 50.0;
        doThrow(new RuntimeException("gateway error")).when(paymentService).processPayment(amount);

        RuntimeException ex = Assertions.assertThrows(RuntimeException.class, () -> paymentController.pay(amount));

        Assertions.assertEquals("gateway error", ex.getMessage());
        verify(paymentService, times(1)).processPayment(amount);
    }
}

