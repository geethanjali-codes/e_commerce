<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
</head>

<body>

<div class="auth-container">

    <form action="${pageContext.request.contextPath}/register" method="post" class="auth-card">

        <h2>Create Account</h2>

        <input type="text" name="name" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email" required>
        <input type="text" name="phone" placeholder="Phone Number" required>
        <input type="password" name="password" placeholder="Password" required>

        <input type="text" name="address1" placeholder="Address Line 1" required>
        <input type="text" name="address2" placeholder="Address Line 2">

        <input type="text" name="city" placeholder="City" required>
        <input type="text" name="state" placeholder="State" required>
        <input type="text" name="pincode" placeholder="Pincode" required>
        <input type="text" name="country" placeholder="Country" required>

        <button type="submit">Register</button>

        <p>Already have an account?
            <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
        </p>

    </form>

</div>

</body>
</html>