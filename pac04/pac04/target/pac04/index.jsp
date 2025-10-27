<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>PAC04 - Login </title>
</head>
<body>
  <form action="login" method="post">
  <input type="text" name="login" placeholder="login" required>
  <input type="password" name="senha" placeholder="senha" required>
  <button type="submit">Logar!!!!!!! </button>
  <a href="registrar.jsp"> Registrar-se</a>
</form>
  <p> ${msg}</p>




  <h2>Expression Language (EL) Test</h2>
<p>1 + 2 = ${1 + 2}</p>
<p>Test String: ${"Hello, JSTL!"}</p>

<h2>JSTL forEach Test</h2>
<c:set var="names" value="${['Ana', 'Bruno', 'Carla']}" />

<ul>
    <c:forEach var="name" items="${names}">
        <li>${name}</li>
    </c:forEach>
</ul>

</body>
</html>
</body>
</html>

