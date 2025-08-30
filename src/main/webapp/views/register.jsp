<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 27/08/2025
  Time: 12:43 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>register</title>
    <style>
        .error{
            color: red;
        }
    </style>
</head>
<body>
<h3>trang dang ki</h3>
<form:form method="post" action="/auth/register" modelAttribute="customer" cssStyle="border: 1px">

    <form:label path="customerName">CustomerName</form:label>
    <form:input path="customerName"/>
    <form:errors path="customerName" cssClass="error"/><br>

    <form:label path="email">email</form:label>
    <form:input path="email"/>
    <form:errors path="email" cssClass="error"/><br>

    <form:label path="password">password</form:label>
    <form:input path="password"/>
    <form:errors path="password" cssClass="error"/><br>

    <form:label path="phone">phone</form:label>
    <form:input path="phone"/>
    <form:errors path="phone" cssClass="error"/><br>

    <input type="submit" value="dang ky">

</form:form>
</body>
</html>
