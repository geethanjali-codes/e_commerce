package com.fashionstore.dao;

import com.fashionstore.model.ProductVariant;
import java.util.List;

public interface ProductVariantDAO {

    boolean addVariant(ProductVariant variant);

    List<ProductVariant> getVariantsByProduct(int productId);

    ProductVariant getVariantById(int variantId);

    boolean updateStock(int variantId, int quantity);

    boolean deleteVariant(int variantId);
}