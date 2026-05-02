package com.fashionstore.dao.impl;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.model.Cart;
import com.fashionstore.util.DBConnection;

import java.sql.*;

public class CartDAOImpl implements CartDAO {

    private Connection conn;

    public CartDAOImpl() {
        conn = DBConnection.getConnection();
    }

    @Override
    public Cart getCartByUser(int userId) {
        Cart cart = null;

        try {
            String sql = "SELECT * FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                cart = new Cart();

                cart.setCartId(rs.getInt("cart_id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setCreatedAt(rs.getTimestamp("created_at"));
                cart.setUpdatedAt(rs.getTimestamp("updated_at"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cart;
    }

    @Override
    public boolean createCart(int userId) {
        boolean status = false;

        try {
            String sql = "INSERT INTO cart(user_id) VALUES (?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}