<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Order Success</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/order-success.css">
</head>

<body>

<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<div class="success-container">

      <div style="text-align:center; margin-top:100px;">

    <h2>✔ Order Placed Successfully</h2>

    <div style="font-size:40px; margin:10px 0;">
        🎉
    </div>

    <p>Your order has been placed successfully.</p>

</div>
    <!-- ORDER DETAILS -->
    <div class="card">
        <h3>Order Details</h3>

        <p><b>Order ID:</b> ${orderId}</p>
        <p><b>Date:</b> ${orderDate}</p>
        <p><b>Payment:</b> ${paymentMethod}</p>
        <p><b>Total:</b> ₹ ${total}</p>
    </div>

    <!-- DELIVERY -->
  

    <!-- ITEMS -->
    <div class="card">
        <h3>Items</h3>

        <c:forEach var="p" items="${cartItems}">
            <div class="item-row">
                <span>${p.productName}</span>
                <span>₹ ${p.price}</span>
            </div>
        </c:forEach>
    </div>

    <div style="margin-top:20px;">
        <a href="${pageContext.request.contextPath}/home">
            <button class="home-btn">Go to Home</button>
        </a>
    </div>

</div>

</body>
</html>