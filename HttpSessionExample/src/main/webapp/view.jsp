<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="jakarta.servlet.http.HttpSession" %>

<%
    // Get the session
    HttpSession sess = request.getSession(false);

    // Validate session
    if (sess == null || sess.getAttribute("username") == null) {
        response.sendRedirect("login.html");
        return;
    }

    String name = (String) sess.getAttribute("sname");
    String course = (String) sess.getAttribute("scourse");
    String email = (String) sess.getAttribute("semail");
%>

<!DOCTYPE html>
<html>
<body>

<h2>Student Registration Details</h2>

<table border="1" cellpadding="8">
    <tr><th>Name</th><td><%= name %></td></tr>
    <tr><th>Course</th><td><%= course %></td></tr>
    <tr><th>Email</th><td><%= email %></td></tr>
</table>

<br><br>
<a href="logout">Logout</a>

</body>
</html>