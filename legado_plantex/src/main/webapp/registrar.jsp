<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>




    <!DOCTYPE html>
    <html lang="pt-br">

    <head>
      <meta charset="UTF-8">
      <meta name="viewport" content="width=device-width, initial-scale=1.0">
      <title>Registrar-se • legado_plantex</title>

      <link rel="stylesheet" href="/legado_plantex/public/styles.css">


    </head>

    <body>
      <header>
        <nav class="navbar">
          <div class="logo">Plantex</div>
          <ul class="nav-links">
            <li><a href="/legado_plantex/index.jsp">Início</a></li>
            <li><a href="/legado_plantex/login.jsp">Login</a></li>
          </ul>
        </nav>
      </header>

      <main class="container">
        <h1>Registrar Usuário</h1>

        <form action="usuario" method="post" class="form-box">
          <label for="nome">Nome:</label>
          <input type="text" name="nome" id="nome" placeholder="Seu nome completo" required>

          <label for="login">Login:</label>
          <input type="text" name="login" id="login" placeholder="Nome de usuário" required>

          <label for="senha">Senha:</label>
          <input type="password" name="senha" id="senha" placeholder="Crie uma senha" required>

          <label for="corTexto">Cor do Texto:</label>
          <input type="color" name="corTexto" id="corTexto" value="#2e4e2a" required>

          <label for="corFundo">Cor de Fundo:</label>
          <input type="color" name="corFundo" id="corFundo" value="#f1fdf2" required>


          <button type="submit" class="btn">Cadastrar</button>
        </form>

        <c:if test="${not empty msg}">
          <p class="msg">${msg}</p>
        </c:if>

        <a href="/legado_plantex/index.jsp" class="btn" style="margin-top: 1rem;">Voltar</a>
      </main>

      <footer>
        Plantex - Versão legado </footer>
    </body>

    </html>