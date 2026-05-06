package com.fashionstore.dao;

import com.fashionstore.model.User;
import java.util.List;

public interface UserDAO {

    // Register
    boolean registerUser(User user);

    // Login
    User loginUser(String email, String password);

    // Getters
    User getUserById(int userId);
    User getUserByEmail(String email);
    User getUserByPhone(String phone);

    // Update
    boolean updateUser(User user);
    boolean updatePassword(int userId, String newPassword);

    // Validations
    boolean emailExists(String email);
    boolean phoneExists(String phone);

    // List
    List<User> getAllUsers();
}