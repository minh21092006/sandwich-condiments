<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Result</title>
</head>
<body>
<h2>Gia vị bạn đã chọn</h2>
<p style="color: red">${msg}</p>
<ul>
    <c:forEach var="c" items="${condiments}">
        <li>${c}</li>
    </c:forEach>
    <a href="./">Chọn lại</a>
</ul>
</body>
</html>
