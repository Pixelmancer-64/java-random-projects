<form action="login" method="post">
  <input type="text" name="login" placeholder="Novo login" required>
  <input type="password" name="senha" placeholder="Nova senha" required>
  
  <select name="perfil">
    <option value="CLIENTE">Cliente</option>
    <option value="ADMINISTRADOR">Administrador</option>
  </select>
  
  <button type="submit">Cadastrar</button>
</form>
