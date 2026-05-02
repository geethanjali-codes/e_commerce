package com.fashionstore.dao.impl;

import com.fashionstore.dao.OrderDAO;
import com.fashionstore.dao.OrderItemDAO;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    private Connection conn;

    public OrderDAOImpl() {
        conn = DBConnection.getConnection();
    }

    @Override
    public boolean placeOrder(int userId) {

        boolean status = false;

        try {
            conn.setAutoCommit(false);

            // 1. Get cart items
            String cartSql = "SELECT ci.*, p.product_name FROM cart_items ci JOIN products p ON ci.product_id = p.product_id WHERE ci.cart_id = (SELECT cart_id FROM cart WHERE user_id=?)";
            PreparedStatement psCart = conn.prepareStatement(cartSql);
            psCart.setInt(1, userId);
            ResultSet rs = psCart.executeQuery();

            List<OrderItem> items = new ArrayList<>();
            double totalAmount = 0;

            while (rs.next()) {
                OrderItem item = new OrderItem();

                item.setProductId(rs.getInt("product_id"));
                item.setProductName(rs.getString("product_name"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getDouble("unit_price"));
                item.setSubtotal(rs.getDouble("quantity") * rs.getDouble("unit_price"));
                item.setSizeLabel(rs.getString("size_label"));

                totalAmount += item.getSubtotal();
                items.add(item);
            }

            // 2. Insert into orders
            String orderSql = "INSERT INTO orders(user_id, total_amount, payment_method, order_status, delivery_address) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement psOrder = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            psOrder.setInt(1, userId);
            psOrder.setDouble(2, totalAmount);
            psOrder.setString(3, "COD");
            psOrder.setString(4, "PLACED");
            psOrder.setString(5, "Default Address");

            int rows = psOrder.executeUpdate();

            if (rows == 0) throw new SQLException("Order failed");

            ResultSet generatedKeys = psOrder.getGeneratedKeys();
            int orderId = 0;

            if (generatedKeys.next()) {
                orderId = generatedKeys.getInt(1);
            }

            // 3. Insert order items
            OrderItemDAO orderItemDAO = new OrderItemDAOImpl(conn);

            for (OrderItem item : items) {
                item.setOrderId(orderId);
                orderItemDAO.addOrderItem(item);
            }

            // 4. Clear cart
            String clearCart = "DELETE FROM cart_items WHERE cart_id = (SELECT cart_id FROM cart WHERE user_id=?)";
            PreparedStatement psClear = conn.prepareStatement(clearCart);
            psClear.setInt(1, userId);
            psClear.executeUpdate();

            conn.commit();
            status = true;

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Order> getOrdersByUser(int userId) {
        List<Order> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM orders WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();

                o.setOrderId(rs.getInt("order_id"));
                o.setUserId(rs.getInt("user_id"));
                o.setOrderDate(rs.getTimestamp("order_date"));
                o.setTotalAmount(rs.getDouble("total_amount"));
                o.setPaymentMethod(rs.getString("payment_method"));
                o.setOrderStatus(rs.getString("order_status"));
                o.setDeliveryAddress(rs.getString("delivery_address"));

                list.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Order getOrderById(int orderId) {
        Order o = null;

        try {
            String sql = "SELECT * FROM orders WHERE order_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                o = new Order();

                o.setOrderId(rs.getInt("order_id"));
                o.setUserId(rs.getInt("user_id"));
                o.setOrderDate(rs.getTimestamp("order_date"));
                o.setTotalAmount(rs.getDouble("total_amount"));
                o.setPaymentMethod(rs.getString("payment_method"));
                o.setOrderStatus(rs.getString("order_status"));
                o.setDeliveryAddress(rs.getString("delivery_address"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return o;
    }
}