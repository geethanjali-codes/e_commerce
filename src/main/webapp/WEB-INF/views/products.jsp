<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Products</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/product.css">
</head>

<body>

<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<div class="products-container">

    <!-- CATEGORY FILTER -->
    <div class="category-bar">

        <a href="${pageContext.request.contextPath}/products">
            <button class="category-btn ${empty param.categoryId ? 'active' : ''}">
                All
            </button>
        </a>

        <c:forEach var="c" items="${categories}">
            <a href="${pageContext.request.contextPath}/products?categoryId=${c.categoryId}">
                <button class="category-btn ${param.categoryId == c.categoryId ? 'active' : ''}">
                    ${c.categoryName}
                </button>
            </a>
        </c:forEach>

    </div>

    <!-- PRODUCT GRID -->
    <div class="product-grid">

        <c:forEach var="p" items="${products}">
            <div class="product-card">

                <!-- IMAGE -->
                <img src="${pageContext.request.contextPath}/${p.imageUrl}" alt="${p.productName}" />

                <!-- NAME -->
                <div class="product-name">${p.productName}</div>

                <!-- PRICE -->
                <div class="product-price">₹ ${p.price}</div>

                <!-- BUTTONS -->
                <div class="product-actions">

                    <!-- VIEW DETAILS -->
                    <a class="view-btn"
                       href="${pageContext.request.contextPath}/product-details?id=${p.productId}">
                        View Details
                    </a>

                    <!-- ✅ UPDATED ADD TO CART -->
                    <form action="${pageContext.request.contextPath}/cart" method="post">
                        <input type="hidden" name="action" value="add">  <!-- 🔥 IMPORTANT -->
                        <input type="hidden" name="productId" value="${p.productId}">
                        <button class="add-btn">Add to Cart</button>
                    </form>

                </div>

            </div>
        </c:forEach>

    </div>

</div>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>