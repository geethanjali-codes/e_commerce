package com.fashionstore.dao.impl;

import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.model.CartItem;
import com.fashionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartItemDAOImpl implements CartItemDAO {

    // ================= SQL =================

    private static final String INSERT_ITEM =
            "INSERT INTO cart_items (cart_id, variant_id, quantity) VALUES (?, ?, ?)";

    private static final String GET_ITEMS_BY_CART =
            "SELECT * FROM cart_items WHERE cart_id = ?";

    private static final String GET_CART_ITEM =
            "SELECT * FROM cart_items WHERE cart_id = ? AND variant_id = ?";

    private static final String UPDATE_QUANTITY =
            "UPDATE cart_items SET quantity = ? WHERE cart_item_id = ?";

    private static final String INCREMENT_QUANTITY =
            "UPDATE cart_items SET quantity = quantity + 1 WHERE cart_item_id = ?";

    private static final String DECREMENT_QUANTITY =
            "UPDATE cart_items SET quantity = quantity - 1 WHERE cart_item_id = ? AND quantity > 1";

    private static final String DELETE_ITEM =
            "DELETE FROM cart_items WHERE cart_item_id = ?";

    private static final String CLEAR_CART =
            "DELETE FROM cart_items WHERE cart_id = ?";

    // ================= HELPER =================

    private CartItem extractCartItem(ResultSet rs) throws SQLException {
        CartItem item = new CartItem();

        item.setCartItemId(rs.getInt("cart_item_id"));
        item.setCartId(rs.getInt("cart_id"));
        item.setVariantId(rs.getInt("variant_id"));
        item.setQuantity(rs.getInt("quantity"));

        return item;
    }

    // ================= METHODS =================

    @Override
    public boolean addToCart(CartItem item) {
        try (Connection con = DBConnection.getConnection()) {

            // 🔥 Check if item already exists
            CartItem existing = getCartItem(item.getCartId(), item.getVariantId());

            if (existing != null) {
                return incrementQuantity(existing.getCartItemId());
            }

            try (PreparedStatement ps = con.prepareStatement(INSERT_ITEM)) {
                ps.setInt(1, item.getCartId());
                ps.setInt(2, item.getVariantId());
                ps.setInt(3, item.getQuantity());

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<CartItem> getCartItemsByCartId(int cartId) {
        List<CartItem> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ITEMS_BY_CART)) {

            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(extractCartItem(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public CartItem getCartItem(int cartId, int variantId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_CART_ITEM)) {

            ps.setInt(1, cartId);
            ps.setInt(2, variantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractCartItem(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean updateQuantity(int cartItemId, int quantity) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_QUANTITY)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean incrementQuantity(int cartItemId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INCREMENT_QUANTITY)) {

            ps.setInt(1, cartItemId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean decrementQuantity(int cartItemId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DECREMENT_QUANTITY)) {

            ps.setInt(1, cartItemId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean removeItem(int cartItemId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_ITEM)) {

            ps.setInt(1, cartItemId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean clearCart(int cartId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(CLEAR_CART)) {

            ps.setInt(1, cartId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}