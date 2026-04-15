package com.marvel.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentStatusResponse {
    private String lastUpdateDate;
    private String status; // CONFIRMED / REJECTED
}