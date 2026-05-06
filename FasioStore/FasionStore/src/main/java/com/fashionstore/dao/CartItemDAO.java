package com.fashionstore.dao;

import com.fashionstore.model.CartItem;
import java.util.List;

public interface CartItemDAO {

    // Add item to cart
    boolean addToCart(CartItem item);

    // Read
    List<CartItem> getCartItemsByCartId(int cartId);

    // 🔥 Useful helper
    CartItem getCartItem(int cartId, int variantId);

    // Update
    boolean updateQuantity(int cartItemId, int quantity);

    // 🔥 Increment / Decrement (very useful for UI buttons)
    boolean incrementQuantity(int cartItemId);
    boolean decrementQuantity(int cartItemId);

    // Delete
    boolean removeItem(int cartItemId);

    // Clear cart
    boolean clearCart(int cartId);
}