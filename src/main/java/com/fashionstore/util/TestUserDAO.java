package com.fashionstore.util;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.User;

import java.util.List;

public class TestUserDAO {

    public static void main(String[] args) {

        UserDAO dao = new UserDAOImpl();

        // INSERT
        User user = new User();
        user.setFullName("Geetha");
        user.setEmail("geetha" + System.currentTimeMillis() + "@gmail.com");
        user.setPhone("9876543210");
        user.setPassword("12345");
        user.setGender("Female");
        user.setAddress("Bangalore");

        boolean inserted = dao.insertUser(user);
        System.out.println("Inserted: " + inserted);

        // GET BY ID
        User u = dao.getUserById(1);
        if (u != null) {
            System.out.println("Found: " + u.getFullName());

            // UPDATE
            u.setFullName("Updated Name");
            boolean updated = dao.updateUser(u);
            System.out.println("Updated: " + updated);
        }

        // ❌ DELETE REMOVED (to avoid foreign key error)

        // GET ALL
        List<User> list = dao.getAllUsers();
        System.out.println("---- ALL USERS ----");
        for (User usr : list) {
            System.out.println(usr.getUserId() + " " + usr.getFullName());
        }
    }
}