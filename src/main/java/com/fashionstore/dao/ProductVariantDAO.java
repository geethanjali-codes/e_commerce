package com.fashionstore.dao;

import com.fashionstore.model.ProductVariant;
import java.util.List;

public interface ProductVariantDAO {

    // Create
    boolean addVariant(ProductVariant variant);

    // Read
    ProductVariant getVariantById(int variantId);
    List<ProductVariant> getVariantsByProductId(int productId);

    // 🔥 Important for UI (size selection)
    ProductVariant getVariantByProductAndSize(int productId, String size);

    // Stock Management
    boolean updateStock(int variantId, int quantity);
    int getStockByVariantId(int variantId);

    // Delete
    boolean deleteVariant(int variantId);
}