<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>PAC04 - Login </title>
</head>
<body>
  <form action="login" method="get">
  <input type="text" name="login" placeholder="Novo login" required>
  <input type="password" name="senha" placeholder="Nova senha" required>
  <select name="perfil">
    <option value="CLIENTE">Cliente</option>
    <option value="ADMINISTRADOR">Administrador</option>
  </select>
  <button type="submit">Logar </button>
  <a href="registrar.jsp" Registrar-se></a>
</form>

</body>
</html>

