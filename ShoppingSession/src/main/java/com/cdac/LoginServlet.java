package com.cdac;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String u = req.getParameter("username");
        String p = req.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.validate(u, p);

        if(user != null){
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            res.sendRedirect("products");
        } else {
            res.sendRedirect("login.jsp");
        }
    }
}