package com.rahul.notification.event;

import com.rahul.notification.service.NotificationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EventConsumers {

    private final NotificationService notificationService;

    public EventConsumers(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "orders", groupId = "notification")
    public void consumeOrderEvent(String message) {
        // Example message: "orderId:1,productId:2,quantity:3"
        notificationService.createNotification(1L, "Order placed successfully: " + message, "ORDER");
    }

    @KafkaListener(topics = "payments", groupId = "notification")
    public void consumePaymentEvent(String message) {
        // Example message: "paymentId:1,orderId:1,amount:1500"
        notificationService.createNotification(1L, "Payment processed successfully: " + message, "PAYMENT");
    }
}
