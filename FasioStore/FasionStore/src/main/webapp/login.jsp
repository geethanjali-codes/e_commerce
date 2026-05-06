<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
</head>

<body>

<div class="auth-container">

    <form action="login" method="post" class="auth-card">

        <h2>Login</h2>

        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>

        <button type="submit">Login</button>

        <p>Don't have an account? 
            <a href="register.jsp">Register</a>
        </p>

    </form>

</div>

</body>
</html>