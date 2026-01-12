package com.example.notification_service.service;

import com.example.notification_service.dto.PaymentSuccessEvent;
import jakarta.persistence.Column;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class NotificationListener {

    private final Set<String> processedPaymentIds = new HashSet<>();

    public void sendNotification(PaymentSuccessEvent event) {
        if (processedPaymentIds.contains(event.getPaymentId())) {
            return;
        }

        processedPaymentIds.add(event.getPaymentId());

        System.out.println("Send Notification:");
        System.out.println("Order ID : " + event.getOrderId());
        System.out.println("Payment : " + event.getPaymentId());
        System.out.println("Amount : " + event.getAmount());
    }
}
