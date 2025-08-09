<%--
  Created by IntelliJ IDEA.
  User: thanh
  Date: 2025/08/09
  Time: 18:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>
        Thêm mới product
    </title>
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
<form action="/ProductServlet?action=Create" method="post">
    <label for="name">Name</label>
    <input type="text" name="name" id="name" ><br>
    <label for="descriptions">Descriptions</label>
    <input type="text" name="descriptions" id="descriptions" ><br>
    <label for="image">Images</label>
    <input type="text" name="image" id="image" ><br>
    <input type="submit" value="Create">
</form>
</body>
</html>
