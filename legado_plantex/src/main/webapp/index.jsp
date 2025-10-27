<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>






    <!DOCTYPE html>
    <html lang="pt-BR">

    <head>
      <meta charset="UTF-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <title>Login • legado_plantex</title>

      <link rel="stylesheet" href="/legado_plantex/public/styles.css">
      <style>
      </style>
    </head>

    <body>
      <!-- Navbar -->
      <header>
        <nav class="navbar">
          <div class="logo">Plantex</div>
          <ul class="nav-links">
            <li><a href="/legado_plantex/index.jsp">Início</a></li>
            <li><a href="/legado_plantex/registrar.jsp">Registrar</a></li>
          </ul>
        </nav>
      </header>

      <!-- Login Form -->
      <main class="container">
        <h1>Login</h1>

        <form action="login" id="loginfrm" class="form-box">
          <label for="login">Login:</label>
          <input type="text" id="login" name="login" placeholder="Digite seu login" required>

          <label for="senha">Senha:</label>
          <input type="password" id="senha" name="senha" placeholder="Digite sua senha" required>

          <button type="submit" class="btn">Entrar</button>
        </form>

        <c:if test="${not empty msg}">
          <p class="msg">${msg}</p>
        </c:if>

        <a href="/legado_plantex/registrar.jsp" class="btn" style="margin-top: 1rem;">Registrar-se</a>
      </main>

      <footer>
        Plantex - Versão legado </footer>

      <script>
        document.querySelector('#loginfrm').addEventListener('submit', async (e) => {
          e.preventDefault();

          const login = document.querySelector('#login').value;
          const senha = document.querySelector('#senha').value;

          try {
            const res = await fetch("/legado_plantex/login", {
              method: "POST",
              body: new URLSearchParams({
                login: login,
                senha: senha
              }),
              headers: {
                "Content-Type": "application/x-www-form-urlencoded"
              }
            });

            if (res.ok) {
              // ✅ Espera um pouco para garantir que cookies sejam aplicados
              await new Promise(resolve => setTimeout(resolve, 100));
              window.location.replace("/legado_plantex/menu.jsp");
            } else {
              const msg = await res.text();
              alert("Erro: " + msg);
            }
          } catch (err) {
            alert("Erro ao conectar com o servidor.");
          }
        });
      </script>

    </body>

    </html>