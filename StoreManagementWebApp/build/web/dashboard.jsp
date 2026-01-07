<!DOCTYPE html>
<html>
<head>
    <title>Store Dashboard</title>
    <style>
        body {
            font-family:inherit;
            background: pink;
            min-height: 100vh;
            margin: 0;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .dashboard {
           
            background: bisque;
            
            width: 350px;
            text-align: center;
            
        }

        .dashboard h2 {
            margin-bottom: 50px;
            color: darkmagenta;
            font-size: 50px;
        }

        .menu a {
            display: inline-flex;
            
            margin: 20px;
            background: palevioletred;
            color: white;
            text-decoration: linen;
            border-radius: 4px;
            font-size: 32px;
            
        }

        .menu a:hover {
            background: rosybrown;
            
            
        }
    </style>
</head>
<body>

<div class="dashboard">
    <h2>Store Dashboard</h2>

    <div class="menu">
        <a href="products.jsp">Manage Products</a>
        <a href="sales.jsp">Make Sale</a>
        <a href="viewSales.jsp">View Sales</a>
    </div>
</div>

</body>
</html>
