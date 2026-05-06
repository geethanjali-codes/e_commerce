package com.fashionstore.dao.impl;

import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    // ================= SQL QUERIES =================

    private static final String INSERT_VARIANT =
            "INSERT INTO product_variants (product_id, size, stock_quantity) VALUES (?, ?, ?)";

    private static final String GET_VARIANT_BY_ID =
            "SELECT * FROM product_variants WHERE variant_id = ?";

    private static final String GET_VARIANTS_BY_PRODUCT =
            "SELECT * FROM product_variants WHERE product_id = ?";

    private static final String GET_VARIANT_BY_PRODUCT_AND_SIZE =
            "SELECT * FROM product_variants WHERE product_id = ? AND size = ?";

    private static final String UPDATE_STOCK =
            "UPDATE product_variants SET stock_quantity = ? WHERE variant_id = ?";

    private static final String GET_STOCK_BY_ID =
            "SELECT stock_quantity FROM product_variants WHERE variant_id = ?";

    private static final String DELETE_VARIANT =
            "DELETE FROM product_variants WHERE variant_id = ?";

    // ================= HELPER =================

    private ProductVariant extractVariant(ResultSet rs) throws SQLException {
        ProductVariant variant = new ProductVariant();

        variant.setVariantId(rs.getInt("variant_id"));
        variant.setProductId(rs.getInt("product_id"));
        variant.setSize(rs.getString("size"));
        variant.setStockQuantity(rs.getInt("stock_quantity"));

        return variant;
    }

    // ================= METHODS =================

    @Override
    public boolean addVariant(ProductVariant variant) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_VARIANT)) {

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setInt(3, variant.getStockQuantity());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public ProductVariant getVariantById(int variantId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_VARIANT_BY_ID)) {

            ps.setInt(1, variantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractVariant(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<ProductVariant> getVariantsByProductId(int productId) {
        List<ProductVariant> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_VARIANTS_BY_PRODUCT)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(extractVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public ProductVariant getVariantByProductAndSize(int productId, String size) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_VARIANT_BY_PRODUCT_AND_SIZE)) {

            ps.setInt(1, productId);
            ps.setString(2, size);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractVariant(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean updateStock(int variantId, int quantity) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_STOCK)) {

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public int getStockByVariantId(int variantId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_STOCK_BY_ID)) {

            ps.setInt(1, variantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("stock_quantity");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public boolean deleteVariant(int variantId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_VARIANT)) {

            ps.setInt(1, variantId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}