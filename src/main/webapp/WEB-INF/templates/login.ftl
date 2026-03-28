<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h1>Login</h1>
<#if RequestParameters.registered??>
    <p style="color:green">Registration successful! Please check your email to verify your account.</p>
</#if>
<#if RequestParameters.verified??>
    <p style="color:green">Email verified! You can now log in.</p>
</#if>
<#if RequestParameters.error??>
    <p style="color:red">Invalid username or password, or account not verified.</p>
</#if>
<form action="/login" method="post">
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
    <input type="text" name="username" placeholder="Username" required><br>
    <input type="password" name="password" placeholder="Password" required><br>
    <button type="submit">Login</button>
</form>
<a href="/register">Don't have an account? Register</a>
</body>
</html>