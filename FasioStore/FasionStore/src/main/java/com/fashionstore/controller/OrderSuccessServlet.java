package com.fashionstore.controller;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Product;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.*;

@WebServlet("/order-success")
public class OrderSuccessServlet extends HttpServlet {

    private ProductDAO productDAO;

    @Override
    public void init() {
        productDAO = new ProductDAOImpl();
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // 🧾 Get user
        User user = (User) session.getAttribute("user");

        // 🛒 Get cart
        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        List<Product> cartItems = new ArrayList<>();
        Map<Integer, Integer> quantities = new HashMap<>();

        double total = 0;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product p = productDAO.getProductById(entry.getKey());

            if (p != null) {
                cartItems.add(p);
                quantities.put(p.getProductId(), entry.getValue());

                total += p.getPrice().doubleValue() * entry.getValue();
            }
        }

        // 📦 Order info
        int orderId = new Random().nextInt(100000);
        Date orderDate = new Date();
        String paymentMethod = request.getParameter("paymentMethod");

        // 📤 Send to JSP
        request.setAttribute("orderId", orderId);
        request.setAttribute("orderDate", orderDate);
        request.setAttribute("paymentMethod", paymentMethod);
        request.setAttribute("total", total);
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("quantities", quantities);
        request.setAttribute("user", user);

        // 🧹 Clear cart after order
        session.removeAttribute("cart");

        request.getRequestDispatcher("/WEB-INF/views/order-success.jsp")
               .forward(request, response);
    }
}