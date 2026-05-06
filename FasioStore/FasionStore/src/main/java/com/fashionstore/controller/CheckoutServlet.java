package com.fashionstore.controller;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.Product;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.*;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;
    private ProductDAO productDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImpl();
        productDAO = new ProductDAOImpl();
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // 🔐 1. GET LOGGED IN USER
        User user = (User) session.getAttribute("user");

        if (user != null) {
            // Fetch fresh user data from DB
            user = userDAO.getUserById(user.getUserId());
            request.setAttribute("user", user);
        }

        // 🛒 2. GET CART (productId → quantity)
        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        List<Product> cartItems = new ArrayList<>();
        Map<Integer, Integer> quantities = new HashMap<>();

        double total = 0;

        if (cart != null) {

            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

                int productId = entry.getKey();
                int qty = entry.getValue();

                Product product = productDAO.getProductById(productId);

                if (product != null) {

                    cartItems.add(product);
                    quantities.put(productId, qty);

                    // ✅ FIXED BigDecimal issue
                    total += product.getPrice().doubleValue() * qty;
                }
            }
        }

        // 📦 3. SEND DATA TO JSP
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("quantities", quantities);
        request.setAttribute("total", total);

        // 🔁 4. FORWARD
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp")
               .forward(request, response);
    }
}