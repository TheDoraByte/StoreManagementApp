<%@page import="model.Product"%>
<%@ page import="java.util.*, dao.ProductDAO, model.Product" %>

<!DOCTYPE html>
<html>
<head>
    <title>Products</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        form, table { margin-top: 20px; }
        input, button { padding: 8px; margin: 5px; }
        table { border-collapse: collapse; width: 80%; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
        th { background: #667eea; color: white; }
        button { background: #667eea; color: white; border: none; }
        a { text-decoration: none; color: #667eea; }
    </style>
</head>
<body>

<h2>Product Management</h2>

<!-- ADD PRODUCT FORM -->
<form action="AddProductServlet" method="post">
    <input type="text" name="name" placeholder="Product Name" required>
    <input type="number" step="0.01" name="price" placeholder="Price" required>
    <input type="number" name="quantity" placeholder="Quantity" required>
    <button type="submit">Add Product</button>
</form>

<!-- VIEW PRODUCTS -->
<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Price</th>
        <th>Quantity</th>
    </tr>

<%
    ProductDAO dao = new ProductDAO();
    List<Product> list = dao.getAllProducts();
    for(Product p : list) {
%>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getName() %></td>
        <td><%= p.getPrice() %></td>
        <td><%= p.getQuantity() %></td>
    </tr>
<%
    }
%>
</table>

<br>
<a href="dashboard.jsp"> Back to Dashboard</a>

</body>
</html>
