package com.fashionstore.dao;

import com.fashionstore.model.OrderItem;
import java.util.List;

public interface OrderItemDAO {

    // Add items to order
    boolean addOrderItem(OrderItem item);

    // 🔥 Bulk insert (very important for checkout)
    boolean addOrderItems(List<OrderItem> items);

    // Read
    List<OrderItem> getItemsByOrderId(int orderId);
}