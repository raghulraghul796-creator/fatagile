package com.payment;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PaymentServiceTest {

    @Test
    void testSuccess() {
        assertTrue(PaymentService.processPayment(500));
    }

    @Test
    void testFailureNegative() {
        assertFalse(PaymentService.processPayment(-100));
    }

    @Test
    void testFailureLimit() {
        assertFalse(PaymentService.processPayment(20000));
    }
}