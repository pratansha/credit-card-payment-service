package com.marvel.payment.service;

import com.marvel.payment.dto.PaymentStatusResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class PaymentService {

    // Mock DB (for assignment)
    private static final Map<String, String> PAYMENT_DB = Map.of(
            "DL123456789", "CONFIRMED",
            "DL000000000", "REJECTED",
            "DL000000001", "REJECTED",
            "DL000000002", "REJECTED",
            "DL000000003", "CONFIRMED",
            "DL123456782", "CONFIRMED",
            "DL123456780", "CONFIRMED",
            "DL123456790", "CONFIRMED"
    );

    public PaymentStatusResponse getPaymentStatus(String paymentReference) {
        if (!PAYMENT_DB.containsKey(paymentReference)) {
            throw new RuntimeException("Payment not found");
        }
        String status = PAYMENT_DB.get(paymentReference);
        return new PaymentStatusResponse(Instant.now().toString(), status);
    }
}