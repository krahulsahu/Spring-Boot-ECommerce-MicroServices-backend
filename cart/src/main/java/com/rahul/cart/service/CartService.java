package com.rahul.cart.service;



import com.rahul.cart.model.CartItem;
import com.rahul.cart.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository repo;

    public CartService(CartRepository repo) {
        this.repo = repo;
    }

    public List<CartItem> getCartByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public CartItem addItemToCart(CartItem item) {
        // Check if the product already exists in the cart for this user
        return repo.save(item);
    }

    public void removeItem(Long id) {
        repo.deleteById(id);
    }

    public void clearCartByUser(Long userId) {
        List<CartItem> items = repo.findByUserId(userId);
        repo.deleteAll(items);
    }
}
