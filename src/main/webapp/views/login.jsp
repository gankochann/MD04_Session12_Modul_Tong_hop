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
    <title>LOGIN</title>
</head>
<body>
<h3>Trang login</h3>
<form:form method="post" modelAttribute="customer"  action="/auth/login">
    
    <form:label path="email">Email</form:label>
    <form:input path="email"/>
    <form:errors path="email"/>

    <form:label path="password">Password</form:label>
    <form:input path="password"/>
    <form:errors path="password"/>

    <input type="submit" value="login">

</form:form>
</body>
</html>
