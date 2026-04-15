package com.marvel.payment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PaymentStatusRetrievalRequest {
    @NotBlank(message = "paymentReference is required")
    private String paymentReference;
}