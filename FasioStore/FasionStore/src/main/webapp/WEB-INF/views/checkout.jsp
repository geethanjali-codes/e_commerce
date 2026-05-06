<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Checkout</title>

    <!-- GLOBAL CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- CHECKOUT CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/checkout.css">
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<div class="checkout-container">

    <!-- LEFT SIDE -->
    <div class="checkout-form">

        <h2>Shipping Details</h2>

        <!-- 🔥 IMPORTANT FORM -->
        <form action="${pageContext.request.contextPath}/order-success" method="post">

            <input type="text" name="fullName" value="${user.fullName}" placeholder="Full Name" required>

            <input type="text" name="phone" value="${user.phone}" placeholder="Phone" required>

            <input type="text" name="addressLine1" value="${user.addressLine1}" placeholder="Address Line 1" required>

            <input type="text" name="addressLine2" value="${user.addressLine2}" placeholder="Address Line 2">

            <div class="row">
                <input type="text" name="city" value="${user.city}" placeholder="City" required>
                <input type="text" name="state" value="${user.state}" placeholder="State" required>
            </div>

            <div class="row">
                <input type="text" name="pincode" value="${user.pincode}" placeholder="Pincode" required>
                <input type="text" name="country" value="${user.country}" placeholder="Country" required>
            </div>

            <h3>Payment Method</h3>

            <label>
                <input type="radio" name="paymentMethod" value="COD" required>
                Cash on Delivery
            </label>

            <label>
                <input type="radio" name="paymentMethod" value="UPI">
                UPI
            </label>

            <label>
                <input type="radio" name="paymentMethod" value="CARD">
                Card
            </label>

            <!-- 🔥 BUTTON -->
            <button type="submit" class="place-order-btn">
                Place Order
            </button>

        </form>

    </div>

    <!-- RIGHT SIDE -->
    <div class="checkout-summary">

        <h3>Order Summary</h3>

        <c:forEach var="p" items="${cartItems}">
            <div class="summary-item">
                <span>${p.productName}</span>
                <span>&#8377; ${p.price}</span>
            </div>
        </c:forEach>

        <hr>

        <h3>Total: &#8377; ${total}</h3>

        <a href="${pageContext.request.contextPath}/cart">Back to Cart</a>

    </div>

</div>

<!-- FOOTER -->
<jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>