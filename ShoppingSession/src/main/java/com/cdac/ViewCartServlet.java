package com.cdac;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ViewCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        List<Integer> cart = (List<Integer>) session.getAttribute("cart");

        req.setAttribute("cart", cart);
        req.getRequestDispatcher("cart.jsp").forward(req, res);
    }
}