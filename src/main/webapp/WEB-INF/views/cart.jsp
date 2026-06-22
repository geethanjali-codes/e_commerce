<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Cart</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/cart.css">
</head>

<body>

<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<div class="cart-container">

    <h2>Your Cart</h2>

    <c:choose>
        <c:when test="${not empty cartItems}">

            <c:forEach var="p" items="${cartItems}">
                <div class="cart-item">

                    <img src="${pageContext.request.contextPath}/${p.imageUrl}" />

                    <div class="cart-info">

                        <h3>${p.productName}</h3>
                        <p>₹ ${p.price}</p>

                        <!-- UPDATE -->
                        <form action="${pageContext.request.contextPath}/cart" method="post">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="productId" value="${p.productId}">

                            <input type="number"
                                   name="quantity"
                                   value="${quantities[p.productId]}"
                                   min="1">

                            <button class="update-btn">Update</button>
                        </form>

                        <!-- REMOVE -->
                        <form action="${pageContext.request.contextPath}/cart" method="post">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="productId" value="${p.productId}">

                            <button class="remove-btn">Remove</button>
                        </form>

                    </div>

                </div>
            </c:forEach>

            <div class="cart-total">
                <h3>Total: ₹ ${total}</h3>
            </div>
            
            <div style="text-align: right; margin-top: 15px;">
    <a href="${pageContext.request.contextPath}/checkout">
        <button class="checkout-btn">Proceed to Checkout</button>
    </a>
</div>

        </c:when>

        <c:otherwise>
            <p class="empty-cart">Your cart is empty</p>
        </c:otherwise>
    </c:choose>

</div>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>