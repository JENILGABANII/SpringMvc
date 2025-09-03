
<%@page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home page</title>
</head>
<body>
<h1>
Hello my name is
${name }
</h1>
<h1>
my age is
${age }
</h1>
<h1>
Date and Time is
${time}
</h1>
<hr>
The marks is
${list}
</hr>
<c:forEach var="item" items="${list}">
<h1>  ${item } </h1>
<h1><c:out value="${item}"></c:out></h1>
<c:forEach var="product" items="${friends}">
<h1> ${product} </h1>
</c:forEach>
</c:forEach>
</body>