package com.rahul.inventory.controller;



import com.rahul.inventory.model.InventoryItem;
import com.rahul.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<InventoryItem> getAll() {
        return service.getAllItems();
    }

    @GetMapping("/{productId}")
    public InventoryItem getByProduct(@PathVariable Long productId) {
        return service.getItemByProductId(productId);
    }
}
