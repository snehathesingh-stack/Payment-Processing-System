package com.payment.system;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PaymentProcessorTest {
    PaymentProcessor processor = new PaymentProcessor();

    @Test
    void testSuccess() {
        assertTrue(processor.processPayment(100.0, "1234567812345678", "123"));
    }

    @Test
    void testFail() {
        assertFalse(processor.processPayment(-1.0, "123", "0"));
    }
}
