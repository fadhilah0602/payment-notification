package com.order_service.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentSuccessEvent {

    private String paymentId;
    private String orderId;
    private BigDecimal amount;
}
