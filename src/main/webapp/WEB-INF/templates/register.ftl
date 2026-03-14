<!DOCTYPE html>
<html>
<body>
<h2>Register</h2>
<form method="post" action="/register">
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
    <input type="text" name="username" placeholder="Username" required>
    <input type="password" name="password" placeholder="Password" required>
    <button type="submit">Register</button>
</form>
<a href="/login">Back to Login</a>
</body>
</html>