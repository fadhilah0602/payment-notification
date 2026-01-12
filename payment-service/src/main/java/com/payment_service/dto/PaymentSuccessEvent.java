package com.payment_service.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentSuccessEvent {

    private String paymentId;
    private String orderId;
    private BigDecimal amount;

    public PaymentSuccessEvent() {}

    public PaymentSuccessEvent(String paymentId, String orderId, BigDecimal amount) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
    }
}
