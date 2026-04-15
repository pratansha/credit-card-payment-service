package com.marvel.payment.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.marvel.payment.dto.PaymentStatusRetrievalRequest;
import com.marvel.payment.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.*;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnPaymentStatus() throws Exception {

        PaymentStatusRetrievalRequest request = new PaymentStatusRetrievalRequest();
        request.setPaymentReference("DL123456789");

        Mockito.when(service.getPaymentStatus("DL123456789")).thenReturn(new com.marvel.payment.dto.PaymentStatusResponse(
                "2026-01-01T10:00:00Z",
                "CONFIRMED"
        ));

        mockMvc.perform(post("/credit-card-payment-api/payment-status").contentType("application/json").content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CONFIRMED"));
    }

    @Test
    void shouldReturnBadRequestForInvalidInput() throws Exception {
        mockMvc.perform(post("/credit-card-payment-api/payment-status").contentType("application/json").content("{}")).andExpect(status().isBadRequest());
    }
}