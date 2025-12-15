package com.cdac;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.util.List;

@WebServlet("/view")
public class ViewStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        List<Student> list = new StudentDAO().getAllStudents();
        req.setAttribute("students", list);

        req.getRequestDispatcher("viewStudents.jsp").forward(req, res);
    }
}