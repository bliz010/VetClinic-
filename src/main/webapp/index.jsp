<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>VetCare - Home</title>
    <style>
        body {
            background-color: #DAA520; /* GoldenRod */
            font-family: Arial, sans-serif;
            color: #fff;
            text-align: center;
            padding-top: 50px;
        }

        h1 {
            font-size: 2.5em;
        }

        a {
            color: #ffffff;
            font-size: 1.2em;
            text-decoration: none;
            display: inline-block;
            margin: 10px;
            padding: 10px 20px;
            border-radius: 8px;
            transition: background-color 0.3s;
        }

        a:hover {
            background-color: #ffffff;
            color: #DAA520;
        }
    </style>
</head>
<body>
    <h1>Welcome to VetClinic-Dog. Where your Pups are our Priority!</h1>
    <ul style="list-style: none; padding: 0;">
        <li><a href="registerPup.jsp">Register a Dog</a></li>
        <li><a href="ViewDogServlet">View Registered Dogs</a></li>
    </ul>
</body>
</html>