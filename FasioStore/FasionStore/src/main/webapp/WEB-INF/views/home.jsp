<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Home</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/home.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<!-- NAVBAR -->
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<!-- 🔥 HERO SECTION -->
<div class="hero">

    <div class="hero-left">
        <!-- ✅ FIXED CLASS -->
        <span class="hero-badge">New Season Collection</span>

        <h1>
            Discover Your Style <br>
            with Fashion Store
        </h1>

        <p>
            Explore the latest trends in fashion for men, women, kids, and accessories.
            Find your perfect style with our curated collection.
        </p>

        <a href="${pageContext.request.contextPath}/products" class="hero-btn">Shop Now</a>
    </div>

    <div class="hero-right">
        <div class="hero-card">
            Trendy Fashion Collection
        </div>
    </div>

</div>

<div class="home-container">

    <!-- CATEGORY BAR -->
    <div class="category-bar">

        <button class="category-btn active">All</button>

        <c:forEach var="c" items="${categories}">
            <button class="category-btn">
                ${c.categoryName}
            </button>
        </c:forEach>

    </div>

    <!-- PRODUCT GRID -->
    <div class="product-grid">

        <c:choose>
            <c:when test="${not empty products}">

                <c:forEach var="p" items="${products}">

                    <div class="product-card">

                        <img src="${pageContext.request.contextPath}/${p.imageUrl}" />

                        <div class="product-name">${p.productName}</div>

                        <div class="product-price">₹ ${p.price}</div>

                        <!-- ADD TO CART -->
                        <form action="${pageContext.request.contextPath}/cart" method="post">
                            <input type="hidden" name="productId" value="${p.productId}">
                            <button class="add-btn">Add to Cart</button>
                        </form>

                    </div>

                </c:forEach>

            </c:when>

            <c:otherwise>
                <div class="no-products">
                    No products available
                </div>
            </c:otherwise>
        </c:choose>

    </div>

</div>

<!-- FOOTER -->
<jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>