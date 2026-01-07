<!DOCTYPE html>
<html>
<head>
    <title>Make Sale</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        input, button { padding: 10px; margin: 5px; }
        button { background: #667eea; color: white; border: none; }
    </style>
</head>
<body>

<h2>Make Sale</h2>

<form action="MakeSaleServlet" method="post">
    <input type="number" name="productId" placeholder="Product ID" required>
    <input type="number" name="quantity" placeholder="Quantity" required>
    <button type="submit">Submit Sale</button>
</form>

<br>
<a href="dashboard.jsp">? Back to Dashboard</a>

</body>
</html>
