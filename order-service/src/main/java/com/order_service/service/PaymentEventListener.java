package com.order_service.service;

import com.order_service.dto.PaymentSuccessEvent;
import com.order_service.entity.Order;
import com.order_service.repository.OrderRepository;
import com.order_service.status.OrderStatus;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventListener {

    private final OrderRepository orderRepository;

    public PaymentEventListener(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void handlePaymentSuccess(PaymentSuccessEvent event) {
        Order order = orderRepository.findById(event.getOrderId()).orElseGet(() -> {
            Order o = new Order();
            o.setOrderId(event.getOrderId());
            o.setStatus(OrderStatus.CREATED);
            return o;
        });

        if(event.getPaymentId().equals(order.getLastPaymentId())) {
            return;
        }

        order.setStatus(OrderStatus.PAID);
        order.setLastPaymentId(event.getPaymentId());

        orderRepository.save(order);
    }
}
