<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, bean.Dog" %>
<%
    @SuppressWarnings("unchecked")
    List<Dog> dogList = (List<Dog>) request.getAttribute("dogList");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Registered Dogs - VetClinic</title>
    <style>
        body {
            background-color: #DAA520;
            font-family: Arial, sans-serif;
            color: white;
            padding: 30px;
            text-align: center;
        }

        table {
            width: 80%;
            margin: 0 auto;
            border-collapse: collapse;
            background-color: white;
            color: #DAA520;
        }

        th, td {
            border: 1px solid #DAA520;
            padding: 10px;
        }

        th {
            background-color: #DAA520;
            color: white;
        }

        a {
            color: white;
            display: block;
            margin-top: 20px;
        }
    </style>
</head>
<body>
    <h1>Registered Dogs</h1>

    <%
        if (dogList == null || dogList.isEmpty()) {
    %>
        <p>No dogs have been registered yet.</p>
    <%
        } else {
    %>
        <table>
            <tr>
                <th>Name</th>
                <th>Breed</th>
                <th>Age</th>
                <th>Owner Email</th>
            </tr>
            <%
                for (Dog dog : dogList) {
            %>
            <tr>
                <td><%= dog.getdogName() %></td>
                <td><%= dog.getBreed() %></td>
                <td><%= dog.getAge() %></td>
                <td><%= dog.getowner_email() %></td>
            </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>

    <a href="index.jsp">Back to Home</a>
</body>
</html>
