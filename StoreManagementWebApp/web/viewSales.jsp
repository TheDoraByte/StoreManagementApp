<%@ page import="java.util.*, dao.SalesDAO, model.Sale" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sales History</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { border-collapse: collapse; width: 90%; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
        th { background: #764ba2; color: white; }
    </style>
</head>
<body>

<h2>Sales History</h2>

<table>
<tr>
    <th>Sale ID</th>
    <th>Product ID</th>
    <th>Quantity</th>
    <th>Total</th>
    <th>Date</th>
</tr>

<%
    SalesDAO dao = new SalesDAO();
    List<Sale> list = dao.getAllSales();
    for (Sale s : list) {
%>
<tr>
    <td><%= s.getSaleId() %></td>
    <td><%= s.getProductId() %></td>
    <td><%= s.getQuantity() %></td>
    <td><%= s.getTotal() %></td>
    <td><%= s.getDate() %></td>
</tr>
<% } %>

</table>

<br>
<a href="dashboard.jsp">? Back to Dashboard</a>

</body>
</html>
