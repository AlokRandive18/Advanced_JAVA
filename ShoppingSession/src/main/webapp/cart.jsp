<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.cdac.Product" %>

<html>
<body>

<h2>Your Cart</h2>

<%
    List<Product> cart = (List<Product>) session.getAttribute("cart");

    if (cart == null || cart.isEmpty()) {
%>
        <p>Cart is empty</p>
<%
    } else {
%>
        <ul>
        <% for (Product p : cart) { %>
            <li><%= p.getName() %> - ₹<%= p.getPrice() %></li>
        <% } %>
        </ul>
<%
    }
%>

<a href="products">Back to Products</a>
</body>
</html>