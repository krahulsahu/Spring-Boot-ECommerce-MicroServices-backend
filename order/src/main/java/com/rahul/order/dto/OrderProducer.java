package com.rahul.order.dto;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderEvent(Long orderId, Long productId, Integer quantity) {
        String message = "orderId:" + orderId + ",productId:" + productId + ",quantity:" + quantity;
        kafkaTemplate.send("orders", message);
    }
}
