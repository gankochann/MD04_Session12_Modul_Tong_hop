<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h3>chao mung ban den voi trang quan ly</h3>
<a href="<%=request.getContextPath()%>/auth/register">Register</a>
<hr>
<h2>ban da co tai khoan?</h2>
<a href="<%=request.getContextPath()%>/auth/login">Login</a>
</body>
</html>