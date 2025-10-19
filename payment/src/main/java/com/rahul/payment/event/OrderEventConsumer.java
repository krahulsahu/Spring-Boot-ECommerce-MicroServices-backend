package com.rahul.payment.event;

import com.rahul.payment.model.Payment;
import com.rahul.payment.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventConsumer {

    private final PaymentService paymentService;

    public OrderEventConsumer(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @KafkaListener(topics = "orders", groupId = "payment")
    public void consumeOrderEvent(String message) {
        // Example message: "orderId:1,productId:2,quantity:3"
        try {
            Long orderId = Long.parseLong(message.split(",")[0].split(":")[1]);
            double amount = Double.parseDouble(message.split(",")[2].split(":")[1]) * 1500; // example price logic

            paymentService.processPayment(orderId, amount);

            System.out.println("Payment processed for order " + orderId);
        } catch (Exception e) {
            System.out.println("Failed to process payment for message: " + message);
        }
    }
}
