<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Product Details</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/product-details.css">
</head>

<body>

<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<div class="details-container">

    <div class="details-card">

        <!-- IMAGE -->
        <div class="details-image">
            <img src="${pageContext.request.contextPath}/${product.imageUrl}" alt="${product.productName}" />
        </div>

        <!-- DETAILS -->
        <div class="details-info">

            <!-- TITLE -->
            <h2>${product.productName}</h2>

            <!-- BRAND (optional if exists in model) -->
            <p class="brand">
                Brand: <strong>${product.brand}</strong>
            </p>

            <!-- PRICE -->
            <p class="price">₹ ${product.price}</p>

            <!-- DESCRIPTION -->
            <p class="desc">
                ${product.description}
            </p>

            <!-- ACTION BUTTONS -->
            <div class="details-actions">

                <!-- ADD TO CART -->
                <form action="${pageContext.request.contextPath}/cart" method="post">
                    <input type="hidden" name="productId" value="${product.productId}">
                    <button class="add-btn">Add to Cart</button>
                </form>

                <!-- BACK BUTTON -->
                <a href="${pageContext.request.contextPath}/products" class="back-btn">
                    ← Back to Products
                </a>

            </div>

        </div>

    </div>

</div>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>