package com.fashionstore.dao;

import com.fashionstore.model.Category;
import java.util.List;

public interface CategoryDAO {

    // Create
    boolean addCategory(Category category);

    // Read
    Category getCategoryById(int categoryId);
    Category getCategoryByName(String categoryName);
    List<Category> getAllCategories();

    // Update
    boolean updateCategory(Category category);

    // Delete
    boolean deleteCategory(int categoryId);
}