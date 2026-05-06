package com.fashionstore.dao;

import com.fashionstore.model.Product;
import java.math.BigDecimal;
import java.util.List;

public interface ProductDAO {

    // Create
    boolean addProduct(Product product);

    // Read
    Product getProductById(int productId);
    List<Product> getAllProducts();

    // 🔥 Filters (VERY IMPORTANT for your UI)
    List<Product> getProductsByCategory(int categoryId);
    List<Product> searchProducts(String keyword);
    List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

    // 🔥 Sorting (useful for frontend)
    List<Product> getProductsSortedByPrice(boolean ascending);

    // 🔥 Status
    List<Product> getActiveProducts();
    
 
    // Update
    boolean updateProduct(Product product);

    // Soft delete (recommended instead of hard delete)
    boolean updateProductStatus(int productId, boolean isActive);

    // Delete (optional if you want hard delete)
    boolean deleteProduct(int productId);
}