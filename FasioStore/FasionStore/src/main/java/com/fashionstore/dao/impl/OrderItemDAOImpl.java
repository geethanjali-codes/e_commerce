package com.fashionstore.dao.impl;

import com.fashionstore.dao.OrderItemDAO;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAOImpl implements OrderItemDAO {

    // ================= SQL =================

    private static final String INSERT_ORDER_ITEM =
            "INSERT INTO order_items (order_id, product_id, variant_id, quantity, price) VALUES (?, ?, ?, ?, ?)";

    private static final String GET_ITEMS_BY_ORDER =
            "SELECT * FROM order_items WHERE order_id = ?";

    // ================= HELPER =================

    private OrderItem extractOrderItem(ResultSet rs) throws Exception {
        OrderItem item = new OrderItem();

        item.setOrderItemId(rs.getInt("order_item_id"));
        item.setOrderId(rs.getInt("order_id"));
        item.setProductId(rs.getInt("product_id"));
        item.setVariantId(rs.getInt("variant_id"));
        item.setQuantity(rs.getInt("quantity"));
        item.setPrice(rs.getBigDecimal("price"));

        return item;
    }

    // ================= METHODS =================

    // Add single item
    @Override
    public boolean addOrderItem(OrderItem item) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_ORDER_ITEM)) {

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getVariantId());
            ps.setInt(4, item.getQuantity());
            ps.setBigDecimal(5, item.getPrice());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔥 Bulk insert (important for checkout)
    @Override
    public boolean addOrderItems(List<OrderItem> items) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_ORDER_ITEM)) {

            for (OrderItem item : items) {
                ps.setInt(1, item.getOrderId());
                ps.setInt(2, item.getProductId());
                ps.setInt(3, item.getVariantId());
                ps.setInt(4, item.getQuantity());
                ps.setBigDecimal(5, item.getPrice());

                ps.addBatch();
            }

            int[] results = ps.executeBatch();

            for (int res : results) {
                if (res == PreparedStatement.EXECUTE_FAILED) {
                    return false;
                }
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Get items by order
    @Override
    public List<OrderItem> getItemsByOrderId(int orderId) {
        List<OrderItem> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ITEMS_BY_ORDER)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(extractOrderItem(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}