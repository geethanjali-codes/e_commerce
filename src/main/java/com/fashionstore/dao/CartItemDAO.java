package com.fashionstore.dao;

import com.fashionstore.model.CartItem;
import java.util.List;

public interface CartItemDAO {

    boolean addToCart(CartItem item);

    List<CartItem> getCartItems(int cartId);

    boolean updateQuantity(int cartItemId, int quantity);

    boolean removeItem(int cartItemId);

    boolean clearCart(int cartId);
}