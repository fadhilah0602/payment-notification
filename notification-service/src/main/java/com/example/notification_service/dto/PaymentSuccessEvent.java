package com.example.notification_service.dto;

import lombok.Data;
import org.hibernate.annotations.EmbeddedTable;

import java.math.BigDecimal;

@Data
public class PaymentSuccessEvent {

    private String paymentId;
    private String orderId;
    private BigDecimal amount;
}
