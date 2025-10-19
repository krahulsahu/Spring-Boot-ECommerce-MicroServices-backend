package com.rahul.payment.service;

import com.rahul.payment.model.Payment;
import com.rahul.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    public Payment processPayment(Long orderId, Double amount) {
        Payment payment = Payment.builder()
                .orderId(orderId)
                .amount(amount)
                .status("SUCCESS") // In real app, integrate payment gateway
                .paymentDate(LocalDateTime.now())
                .build();
        return repo.save(payment);
    }

    public List<Payment> getPaymentsByOrder(Long orderId) {
        return repo.findByOrderId(orderId);
    }

    public List<Payment> getAllPayments() {
        return repo.findAll();
    }
}
