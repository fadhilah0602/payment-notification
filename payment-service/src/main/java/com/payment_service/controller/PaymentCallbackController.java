package com.payment_service.controller;

import com.payment_service.dto.PaymentCallbackRequest;
import com.payment_service.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentCallbackController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/callback")
    public ResponseEntity<String> callback(@RequestBody PaymentCallbackRequest request) {
        paymentService.processCallback(request);
        return ResponseEntity.ok("OK");
    }
}
