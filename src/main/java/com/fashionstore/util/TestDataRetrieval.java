package com.fashionstore.util;

import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.ProductVariantDAO;

import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.dao.impl.ProductVariantDAOImpl;

import com.fashionstore.model.Category;
import com.fashionstore.model.Product;
import com.fashionstore.model.ProductVariant;

public class TestDataRetrieval {

    public static void main(String[] args) {

        // ================= CATEGORY TEST =================
        System.out.println("===== CATEGORIES =====");

        CategoryDAO categoryDAO = new CategoryDAOImpl();
        List<Category> categories = categoryDAO.getAllCategories();

        for (Category c : categories) {
            System.out.println(c.getCategoryId() + " - " + c.getCategoryName());
        }


        // ================= PRODUCT TEST =================
        System.out.println("\n===== PRODUCTS =====");

        ProductDAO productDAO = new ProductDAOImpl();
        List<Product> products = productDAO.getAllProducts();

        for (Product p : products) {
            System.out.println(
                p.getProductId() + " | " +
                p.getProductName() + " | " +
                p.getPrice()
            );
        }


        // ================= VARIANT TEST =================
        System.out.println("\n===== PRODUCT VARIANTS =====");

        ProductVariantDAO variantDAO = new ProductVariantDAOImpl();

        // Example: productId = 1
        List<ProductVariant> variants = variantDAO.getVariantsByProductId(1);

        for (ProductVariant v : variants) {
            System.out.println(
                "Variant ID: " + v.getVariantId() +
                " | Size: " + v.getSize() +
                " | Stock: " + v.getStockQuantity()
            );
        }
    }
}