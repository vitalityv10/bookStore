<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
</head>
<body>

<h2>Login</h2>

<form action="login" method="post">

    <#if errorMessage??>
        <p style="color: red;">${errorMessage}</p>
    </#if>
    <div>
        <label for="username">Ім'я користувача:</label><br>
        <input type="text" id="username" name="username" required>
    </div>
    <br>
    <div>
        <label for="password">Пароль:</label><br>
        <input type="password" id="password" name="password" required>
    </div>

    <br>

    <button type="submit">login</button>
</form>

<hr>
<p><a href="hello">Повернутися на головну</a></p>

</body>
</html>