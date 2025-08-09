<%--
  Created by IntelliJ IDEA.
  User: thanh
  Date: 2025/08/09
  Time: 23:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>update</title>
    <style>
        form{
            border:  1px solid blue;
            border-radius: 20px;
            padding: 10px;
        }
        input[type= "text" ]{
            width: 300px;
            height: 40px;
            border-radius:  15px;
            display: block;
        }
    </style>
</head>
<body>
<form action="/ProductServlet?action=Update" method="post">
    <label for="id">id</label>
    <input type="text" name="id" id="id" value="${product.id}" readonly>
    <label for="name">Name</label>
    <input type="text" name="name" id="name" value="${product.name}" ><br>
    <label for="descriptions">Descriptions</label>
    <input type="text" name="descriptions" id="descriptions" value="${product.descriptions}"><br>
    <label for="image">Images</label>
    <input type="text" name="image" id="image" value="${product.image}"><br>
    <input type="submit" value="Update">
</form>
</body>
</html>
