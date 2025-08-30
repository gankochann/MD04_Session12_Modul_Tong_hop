<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 27/08/2025
  Time: 9:05 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>home</title>
</head>
<body>
<h3>Danh sach books</h3>
<div style="display: flex ;align-items: center;gap: 20px" >
    <c:forEach items="${booksList}" var="book">
        <div style="text-align: center ;padding: 15px ; border: 1px black solid">
            <img src="${book.image}" alt="${book.title}" width="150px" height="120px">
            <p><b>Ten sach : </b>${book.title}</p>
            <p><b>Tac gia : </b>${book.author}</p>
            <a href="">Add to card</a>
        </div>
    </c:forEach>
</div>
</body>
</html>
