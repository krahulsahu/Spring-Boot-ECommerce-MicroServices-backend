package com.rahul.cart.controller;

import com.rahul.cart.model.CartItem;
import com.rahul.cart.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public List<CartItem> getUserCart(@PathVariable Long userId) {
        return service.getCartByUser(userId);
    }

    @PostMapping
    public CartItem addToCart(@RequestBody CartItem item) {
        return service.addItemToCart(item);
    }

    @DeleteMapping("/{id}")
    public String removeFromCart(@PathVariable Long id) {
        service.removeItem(id);
        return "Removed cart item with id: " + id;
    }

    @DeleteMapping("/clear/{userId}")
    public String clearUserCart(@PathVariable Long userId) {
        service.clearCartByUser(userId);
        return "Cleared cart for userId: " + userId;
    }
}

