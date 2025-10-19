package com.rahul.inventory.dto;

import com.rahul.inventory.service.InventoryService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final InventoryService inventoryService;

    public OrderConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "orders", groupId = "inventory")
    public void consumeOrder(String message) {
        // Example message format: "orderId:1,productId:2,quantity:3"
        try {
            String[] parts = message.split(",");
            Long productId = Long.parseLong(parts[1].split(":")[1]);
            int qty = Integer.parseInt(parts[2].split(":")[1]);

            // Reduce stock by ordered quantity
            inventoryService.updateStock(productId, -qty);

            System.out.println("Stock updated for product " + productId + " by -" + qty);
        } catch (Exception e) {
            System.out.println("Failed to process order message: " + message);
        }
    }
}
