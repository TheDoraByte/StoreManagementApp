<!DOCTYPE html>
<html>
<head>
    <title>Store Login</title>
    <style>
        body {
            font-family: Arial;
            background: linear-gradient(120deg, #667eea, #764ba2);
            display: flex;
            height: 100vh;
            align-items: center;
            justify-content: center;
        }
        .card {
            background: white;
            padding: 30px;
            width: 300px;
            border-radius: 10px;
            
        }
        input, button {
            width: 100%;
            padding: 10px;
            margin-top: 10px;
        }
        button {
            background: #667eea;
            color: white;
            border: none;
        }
    </style>
</head>
<body>

<div class="card">
    <h2 align="center">Store Login</h2>
    <form action="LoginServlet" method="get">
        Username:<input type="text" name="username" placeholder="Username" required>
        Password:<input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
        <center> New User?<a href="Reg.html"> Click here</a> </center>
    </form>
</div>

</body>
</html>
