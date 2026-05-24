<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Shopping Cart</title>
</head>

<body>

<h2>Your Shopping Cart</h2>

<c:choose>

    <c:when test="${not empty cartItems}">
        <ul>

            <c:forEach var="item" items="${cartItems}">
                <li>${item}</li>
            </c:forEach>

        </ul>
    </c:when>

    <c:otherwise>
        <p>Your cart is empty.</p>
    </c:otherwise>

</c:choose>

</body>
</html>
