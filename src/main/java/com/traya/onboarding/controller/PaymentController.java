package com.traya.onboarding.controller;

import com.traya.onboarding.dto.payment.request.PaymentConfirmationRequest;
import com.traya.onboarding.dto.payment.request.PaymentInitiationRequest;
import com.traya.onboarding.dto.payment.request.RefundRequest;
import com.traya.onboarding.dto.payment.response.PaymentConfirmationResponse;
import com.traya.onboarding.dto.payment.response.PaymentInitiationResponse;
import com.traya.onboarding.dto.payment.response.RefundResponse;
import com.traya.onboarding.dto.payment.response.TransactionDetailsResponse;
import com.traya.onboarding.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/{paymentId}/initiate")
    public ResponseEntity<PaymentInitiationResponse> initiatePayment(@Valid @RequestBody PaymentInitiationRequest request) {
        try {
            var response = paymentService.initiatePayment(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to initiate payment: " + e.getMessage());
        }
    }

    @PostMapping("/{paymentId}/confirm")
    public ResponseEntity<PaymentConfirmationResponse> confirmPayment(@Valid @RequestBody PaymentConfirmationRequest request) {
        try {
            var response = paymentService.confirmPayment(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to confirm payment: " + e.getMessage());
        }
    }

    @PostMapping("/{paymentId}/refund")
    public ResponseEntity<RefundResponse> processRefund(@Valid @RequestBody RefundRequest request) {
        try {
            var response = paymentService.processRefund(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to process refund: " + e.getMessage());
        }
    }

    @GetMapping("/transactions/{transactionId}")
    public ResponseEntity<TransactionDetailsResponse> getTransactionDetails(@PathVariable String transactionId) {
        try {
            var response = paymentService.getTransactionDetails(transactionId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch transaction details: " + e.getMessage());
        }
    }

    // TODO: Gateway webhook
}
