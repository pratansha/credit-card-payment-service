package com.marvel.payment.controller;

import com.marvel.payment.dto.PaymentStatusResponse;
import com.marvel.payment.dto.PaymentStatusRetrievalRequest;
import com.marvel.payment.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;

@Slf4j
@RestController
@RequestMapping("/credit-card-payment-api")
public class PaymentController {
    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @Operation(summary = "Get payment status", description = "Retrieve credit card payment status using payment reference")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment found", content = @Content(schema = @Schema(implementation = PaymentStatusResponse.class))),
            @ApiResponse(responseCode = "404", description = "Payment not found"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping("/payment-status")
    public PaymentStatusResponse getPaymentStatus(@Valid @RequestBody PaymentStatusRetrievalRequest request) {
        log.info("Received payment status request for ref: {}", request.getPaymentReference());
        return service.getPaymentStatus(request.getPaymentReference());
    }
}