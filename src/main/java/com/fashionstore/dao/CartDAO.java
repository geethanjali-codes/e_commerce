package com.fashionstore.dao;

import com.fashionstore.model.Cart;

public interface CartDAO {

    Cart getCartByUser(int userId);

    boolean createCart(int userId);
}