package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class CartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String> cart = new ArrayList<>();

        cart.add("Laptop");
        cart.add("Mobile");
        cart.add("Headphones");

        request.setAttribute("cartItems", cart);

        RequestDispatcher rd = request.getRequestDispatcher("/cart.jsp");

        rd.forward(request, response);
    }
}
