<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 27/08/2025
  Time: 9:06 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>book manage</title>
</head>
<body>
<h2>quan ly danh sach BOOKS</h2>
<table border="1px">
    <thead>
    <tr>
        <th>TIEU DE</th>
        <th>TAC GIA</th>
        <th>GIA</th>
        <th>NAM XUAT BAN</th>
        <th>HINH ANH</th>
        <th>hanh dong</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listBook}" var="book">
        <tr>
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>${book.price}</td>
            <td>${book.publishYear}</td>
            <td><img src="${book.image}" alt="" width="50px" height="50px"></td>
            <td>
                <a href="<%=request.getContextPath()%>/books/update?id=${book.id}">Sua</a>
                <a href="<%=request.getContextPath()%>/books/delete?id=${book.id}" onclick="return confirm('ban co chac muon xoa khoong?')">Xoa</a>
            </td>
        </tr>

    </c:forEach>
    </tbody>
</table>

<a href="<%=request.getContextPath()%>/books/addBook">Them book</a>
</body>
</html>
