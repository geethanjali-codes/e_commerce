package com.fashionstore.dao.impl;

import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    @Override
    public boolean addVariant(ProductVariant v) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO product_sizes(product_id, size_label, stock_quantity, sku_code, is_available) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, v.getProductId());
            ps.setString(2, v.getSizeLabel());
            ps.setInt(3, v.getStockQuantity());
            ps.setString(4, v.getSkuCode());
            ps.setBoolean(5, v.isAvailable());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<ProductVariant> getVariantsByProduct(int productId) {
        List<ProductVariant> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM product_sizes WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ProductVariant v = new ProductVariant();
                v.setProductVariantId(rs.getInt("product_size_id"));
                v.setProductId(rs.getInt("product_id"));
                v.setSizeLabel(rs.getString("size_label"));
                v.setStockQuantity(rs.getInt("stock_quantity"));
                v.setSkuCode(rs.getString("sku_code"));
                v.setAvailable(rs.getBoolean("is_available"));

                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public ProductVariant getVariantById(int variantId) {
        ProductVariant v = null;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM product_sizes WHERE product_size_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, variantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                v = new ProductVariant();
                v.setProductVariantId(rs.getInt("product_size_id"));
                v.setProductId(rs.getInt("product_id"));
                v.setSizeLabel(rs.getString("size_label"));
                v.setStockQuantity(rs.getInt("stock_quantity"));
                v.setSkuCode(rs.getString("sku_code"));
                v.setAvailable(rs.getBoolean("is_available"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return v;
    }

    @Override
    public boolean updateStock(int variantId, int quantity) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE product_sizes SET stock_quantity=? WHERE product_size_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public boolean deleteVariant(int variantId) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM product_sizes WHERE product_size_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, variantId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}