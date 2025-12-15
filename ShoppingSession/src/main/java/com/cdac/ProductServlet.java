package com.cdac;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        ProductDAO dao = new ProductDAO();
        req.setAttribute("products", dao.getAllProducts());
        req.getRequestDispatcher("products.jsp").forward(req, res);
    }
}