<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.*,com.fashionstore.model.Product,com.fashionstore.model.Category" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
.card img {
    height: 200px;
    object-fit: cover;
}
</style>

</head>
<body>

<div class="container mt-4">

    <!-- 🔷 CATEGORIES -->
    <h3 class="text-center mb-4">Categories</h3>

    <div class="row">
        <%
            List<Category> clist = (List<Category>) request.getAttribute("categories");

            if (clist != null) {
                for (Category c : clist) {
        %>

        <div class="col-md-3 text-center mb-4">
            <div class="card p-3 shadow-sm">
                <img src="<%=c.getImageUrl()%>" class="img-fluid" style="height:100px;">
                <h5 class="mt-2"><%=c.getCategoryName()%></h5>
            </div>
        </div>

        <%
                }
            }
        %>
    </div>


    <!-- 🔷 LATEST PRODUCTS -->
    <h3 class="text-center mt-5 mb-4">Latest Products</h3>

    <div class="row">
        <%
            List<Product> plist = (List<Product>) request.getAttribute("products");

            if (plist != null) {
                for (Product p : plist) {
        %>

        <div class="col-md-3 mb-4">
            <div class="card shadow-sm">
                <img src="<%=p.getImageUrl()%>" class="card-img-top">

                <div class="card-body text-center">
                    <h5><%=p.getProductName()%></h5>
                    <p>₹ <%=p.getDiscountPrice()%></p>

                    <a href="viewProduct?id=<%=p.getProductId()%>" class="btn btn-primary btn-sm">
                        View
                    </a>
                </div>
            </div>
        </div>

        <%
                }
            }
        %>
    </div>

</div>

</body>
</html>