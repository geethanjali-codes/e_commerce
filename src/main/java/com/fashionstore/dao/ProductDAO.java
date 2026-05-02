package com.fashionstore.dao;

import com.fashionstore.model.Product;
import java.util.List;

public interface ProductDAO {

    boolean addProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(int productId);

    List<Product> getProductsByCategory(int categoryId);

    boolean updateProduct(Product product);

    boolean deleteProduct(int productId);
    List<Product> getLatestProducts(int limit);
}