<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.cdac.Product" %>

<html>
<body>

<h2>Products</h2>

<%
    List<Product> products = (List<Product>) request.getAttribute("products");
%>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Price</th>
        <th>Action</th>
    </tr>

<% for (Product p : products) { %>
    <tr>
        <td><%= p.getName() %></td>
        <td><%= p.getPrice() %></td>
        <td>
            <a href="cart?id=<%= p.getId() %>">Add to Cart</a>
        </td>
    </tr>
<% } %>

</table>

</body>
</html>