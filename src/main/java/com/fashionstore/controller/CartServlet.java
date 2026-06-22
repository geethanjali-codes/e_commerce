package com.fashionstore.controller;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.*;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;

    @Override
    public void init() {
        productDAO = new ProductDAOImpl();
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession();

        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
        }

        // ================= ADD =================
        if ("add".equals(action)) {

            int productId = Integer.parseInt(request.getParameter("productId"));

            cart.put(productId, cart.getOrDefault(productId, 0) + 1);
        }

        // ================= UPDATE =================
        else if ("update".equals(action)) {

            int productId = Integer.parseInt(request.getParameter("productId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            if (quantity <= 0) {
                cart.remove(productId);
            } else {
                cart.put(productId, quantity);
            }
        }

        // ================= REMOVE =================
        else if ("remove".equals(action)) {

            int productId = Integer.parseInt(request.getParameter("productId"));
            cart.remove(productId);
        }

        session.setAttribute("cart", cart);

        response.sendRedirect(request.getContextPath() + "/cart");
    }

    // ================= VIEW CART =================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        List<Product> cartItems = new ArrayList<>();
        Map<Integer, Integer> quantities = new HashMap<>();

        double total = 0;

        if (cart != null) {

            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

                Product product = productDAO.getProductById(entry.getKey());

                if (product != null) {
                    cartItems.add(product);
                    quantities.put(product.getProductId(), entry.getValue());

                    total += product.getPrice().doubleValue() * entry.getValue();
                }
            }
        }

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("quantities", quantities);
        request.setAttribute("total", total);

        request.getRequestDispatcher("/WEB-INF/views/cart.jsp")
               .forward(request, response);
    }
}