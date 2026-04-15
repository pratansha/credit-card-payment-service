package com.marvel.payment.service;

import com.marvel.payment.dto.PaymentStatusResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {
    private final PaymentService service = new PaymentService();

    @Test
    void shouldReturnConfirmedStatus() {
        PaymentStatusResponse response = service.getPaymentStatus("DL123456789");
        assertNotNull(response);
        assertEquals("CONFIRMED", response.getStatus());
    }

    @Test
    void shouldReturnRejectedStatus() {
        PaymentStatusResponse response = service.getPaymentStatus("DL000000000");
        assertEquals("REJECTED", response.getStatus());
    }

    @Test
    void shouldThrowExceptionWhenPaymentNotFound() {
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getPaymentStatus("INVALID"));
        assertEquals("Payment not found", ex.getMessage());
    }
}