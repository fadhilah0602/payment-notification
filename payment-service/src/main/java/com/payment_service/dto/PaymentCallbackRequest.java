package com.payment_service.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentCallbackRequest {

    private String paymentId;
    private String orderId;
    private BigDecimal amount;
}
