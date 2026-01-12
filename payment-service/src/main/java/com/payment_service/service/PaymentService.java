package com.payment_service.service;

import com.payment_service.dto.PaymentCallbackRequest;
import com.payment_service.dto.PaymentSuccessEvent;
import com.payment_service.entity.Payment;
import com.payment_service.repository.PaymentRepository;
import com.payment_service.status.PaymentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PaymentEventPublisher eventPublisher;

    public void processCallback(PaymentCallbackRequest request) {
        Optional<Payment> exist = paymentRepository.findByPaymentId(request.getPaymentId());

        if(exist.isPresent()) {
            return;
        }

        Payment payment = new Payment();

        payment.setPaymentId(request.getPaymentId());
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.SUCCESS);

        paymentRepository.save(payment);

        PaymentSuccessEvent event = new PaymentSuccessEvent(
                payment.getPaymentId(),
                payment.getOrderId(),
                payment.getAmount()
        );
        eventPublisher.publishPaymentSuccess(event);
    }
}
