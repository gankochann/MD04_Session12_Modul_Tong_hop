<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 27/08/2025
  Time: 11:34 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>updateBook</title>
</head>
<body>
<h3>Form update Books</h3>
<form:form method="post" modelAttribute="bookDtoUpdate" action="/books/update" enctype="multipart/form-data">
    <form:input path="id" type="hidden" />

    <form:label path="title">tieu de</form:label>
    <form:input path="title" />
    <form:errors path="title"/><br>

    <form:label path="author">author</form:label>
    <form:input path="author"/>
    <form:errors path="author"/><br>

    <form:label path="price">price</form:label>
    <form:input path="price"/>
    <form:errors path="price"/><br>

    <form:label path="publishYear">publishYear</form:label>
    <form:input path="publishYear"/>
    <form:errors path="publishYear"/><br>

    <form:label path="image">Image</form:label>
    <input type="file" id="image" name="image"/><br>
    <img src="${bookDtoUpdate.oldUrl}" alt="${bookDtoUpdate.title}" width="50px" height="50px">

    <form:hidden path="oldUrl"/><br>

    <input type="submit" value="Update"/>

</form:form>
</body>
</html>
