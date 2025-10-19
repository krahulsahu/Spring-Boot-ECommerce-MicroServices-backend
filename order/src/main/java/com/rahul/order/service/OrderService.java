package com.rahul.order.service;


import com.rahul.order.model.Order;
import com.rahul.order.dto.OrderProducer;
import com.rahul.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final OrderProducer producer;

    public OrderService(OrderRepository repo, OrderProducer producer) {
        this.repo = repo;
        this.producer = producer;
    }

    public Order createOrder(Order order) {
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("CREATED");
        Order saved = repo.save(order);

        // Publish Kafka event for inventory/payment
        producer.publishOrderEvent(saved.getId(), saved.getProductId(), saved.getQuantity());
        return saved;
    }

    public List<Order> getOrdersByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}
