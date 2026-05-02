package com.fashionstore.dao;

import com.fashionstore.model.Order;
import java.util.List;

public interface OrderDAO {

    boolean placeOrder(int userId);

    List<Order> getOrdersByUser(int userId);

    Order getOrderById(int orderId);
}