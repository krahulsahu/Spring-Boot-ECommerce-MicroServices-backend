package com.rahul.product.service;


import com.rahul.product.model.Product;
import com.rahul.product.repository.ProductRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public ProductService(ProductRepository repo, KafkaTemplate<String, String> kafkaTemplate) {
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Product saveProduct(Product product) {
        Product saved = repo.save(product);
        // Publish product creation to Kafka
        kafkaTemplate.send("products", "Product created: " + saved.getId());
        return saved;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}
