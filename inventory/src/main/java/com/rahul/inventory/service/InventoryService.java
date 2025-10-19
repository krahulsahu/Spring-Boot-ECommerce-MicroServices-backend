package com.rahul.inventory.service;



import com.rahul.inventory.model.InventoryItem;
import com.rahul.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repo;

    public InventoryService(InventoryRepository repo) {
        this.repo = repo;
    }

    public List<InventoryItem> getAllItems() {
        return repo.findAll();
    }

    public InventoryItem getItemByProductId(Long productId) {
        return repo.findByProductId(productId).orElse(null);
    }

    public InventoryItem updateStock(Long productId, int quantityChange) {
        InventoryItem item = repo.findByProductId(productId)
                .orElse(InventoryItem.builder().productId(productId).quantity(0).build());

        item.setQuantity(item.getQuantity() + quantityChange);
        return repo.save(item);
    }
}
