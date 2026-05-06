package com.fashionstore.dao;

import com.fashionstore.model.Order;
import java.util.List;

public interface OrderDAO {

    // 🔥 Place Order
    int placeOrder(Order order);

    // Read
    Order getOrderById(int orderId);
    List<Order> getOrdersByUserId(int userId);

    // 🔥 Status management
    boolean updateOrderStatus(int orderId, String status);

    // Optional
    List<Order> getAllOrders();
}