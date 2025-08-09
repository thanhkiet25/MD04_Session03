<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: thanh
  Date: 2025/08/08
  Time: 21:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>List Product</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            display: flex;
            flex-direction: column ;
            justify-content: center;
            align-items: center;
        }
        table{
            border-radius: 10px;

            border: 1px solid #ccc;
        }
        table, tr, th, td {
            border: 1px solid #ccc;
            border-radius: 10px;
        }
       img{
          width: 100px;
          height: 100px;
        }
    </style>
</head>
<body>

<table border="1">
  <thead>
  <tr>
    <th>ID</th>
    <th>Name</th>
    <th>Descriptions</th>
    <th>Images</th>
    <th>Action</th>
  </tr>
  </thead>
  <tbody>
  <c:forEach items="${listProduct}" var="product" varStatus="loop" >
    <tr>
      <td>${loop.index +1}</td>
      <td>${product.name}</td>
      <td>${product.descriptions}</td>
      <td><img src="${product.image}" alt="">img</td>
      <td>
        <button><a href="/ProductServlet?id=${product.id}&action=initUpdate">update</a></button>
        <button><a href="/ProductServlet?id=${product.id}&action=delete">xoa</a></button>
      </td>
    </tr>
  </c:forEach>

  </tbody>
</table>
<button><a href="NewProduct.jsp">Add_Product</a></button>
</body>
</html>
