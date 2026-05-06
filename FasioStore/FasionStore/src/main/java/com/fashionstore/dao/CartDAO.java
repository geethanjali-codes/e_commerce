package com.fashionstore.dao;

import com.fashionstore.model.Cart;

public interface CartDAO {

    // Create
    boolean createCart(int userId);

    // Read
    Cart getCartById(int cartId);
    Cart getCartByUserId(int userId);

    // 🔥 Very useful
    Cart getOrCreateCartByUserId(int userId);

    // Delete
    boolean deleteCart(int cartId);

    // Validation
    boolean cartExistsByUserId(int userId);
}