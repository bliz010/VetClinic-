<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register a Dog - VetClinic</title>
    <style>
        body {
            background-color: #DAA520;
            font-family: Arial, sans-serif;
            color: white;
            text-align: center;
            padding: 30px;
        }

        input, textarea {
            width: 40%;
            padding: 8px;
            margin: 8px 0;
        }

        input[type="submit"] {
            background-color: white;
            color: #DAA520;
            border: none;
            padding: 10px 20px;
            cursor: pointer;
        }

        a {
            color: white;
            display: block;
            margin-top: 20px;
        }
    </style>
</head>
<body>
    <h1>Register Your Dog</h1>
    <form action="RegisterDogServlet" method="post">
        <input type="text" name="dogName" placeholder="Dog's Name" required><br>
        <input type="text" name="breed" placeholder="Breed" required><br>
        <input type="number" name="age" placeholder="Age" required><br>
        <input type="email" name="ownerEmail" placeholder="Owner's Email" required><br>
        <input type="submit" value="Submit">
    </form>
    <a href="index.jsp">Back to Home</a>
</body>
</html>