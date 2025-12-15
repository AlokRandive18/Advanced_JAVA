<%@ page import="java.util.List" %>
<%@ page import="com.cdac.controller.Student" %>

<h2>All Students</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Mobile</th>
</tr>

<%
    List<Student> list = (List<Student>) request.getAttribute("students");
    for (Student s : list) {
%>
<tr>
    <td><%=s.getId()%></td>
    <td><%=s.getName()%></td>
    <td><%=s.getEmail()%></td>
    <td><%=s.getMobile()%></td>
</tr>
<% } %>

</table>