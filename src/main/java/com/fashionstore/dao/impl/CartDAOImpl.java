package com.fashionstore.dao.impl;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.model.Cart;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CartDAOImpl implements CartDAO {

    // ================= SQL =================

    private static final String CREATE_CART =
            "INSERT INTO cart (user_id) VALUES (?)";

    private static final String GET_CART_BY_ID =
            "SELECT * FROM cart WHERE cart_id = ?";

    private static final String GET_CART_BY_USER =
            "SELECT * FROM cart WHERE user_id = ?";

    private static final String DELETE_CART =
            "DELETE FROM cart WHERE cart_id = ?";

    private static final String CHECK_CART_EXISTS =
            "SELECT 1 FROM cart WHERE user_id = ?";

    // ================= HELPER =================

    private Cart extractCart(ResultSet rs) throws Exception {
        Cart cart = new Cart();

        cart.setCartId(rs.getInt("cart_id"));
        cart.setUserId(rs.getInt("user_id"));
        cart.setCreatedAt(rs.getTimestamp("created_at"));

        return cart;
    }

    // ================= METHODS =================

    // Create Cart
    @Override
    public boolean createCart(int userId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(CREATE_CART)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Get Cart by ID
    @Override
    public Cart getCartById(int cartId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_CART_BY_ID)) {

            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractCart(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get Cart by User ID
    @Override
    public Cart getCartByUserId(int userId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_CART_BY_USER)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractCart(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get or Create Cart
    @Override
    public Cart getOrCreateCartByUserId(int userId) {

        Cart cart = getCartByUserId(userId);

        if (cart != null) {
            return cart;
        }

        boolean created = createCart(userId);

        if (created) {
            return getCartByUserId(userId);
        }

        return null;
    }

    // Delete Cart
    @Override
    public boolean deleteCart(int cartId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_CART)) {

            ps.setInt(1, cartId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Check if Cart Exists for User
    @Override
    public boolean cartExistsByUserId(int userId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(CHECK_CART_EXISTS)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}