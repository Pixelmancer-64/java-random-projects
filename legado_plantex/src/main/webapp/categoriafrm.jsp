<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>




    <!DOCTYPE html>
    <html lang="pt-BR">

    <head>
      <meta charset="UTF-8">
      <title>Registrar Categoria • legado_plantex</title>
      <link rel="stylesheet" href="/legado_plantex/public/styles.css">


    </head>

    <body>
      <!-- Navbar -->
      <header>
        <nav class="navbar">
          <div class="logo">Plantex</div>
          <ul class="nav-links">
            <li><a href="/legado_plantex/index.jsp">Início</a></li>
            <li><a href="/legado_plantex/categorias">Categorias</a></li>
            <li><a href="/legado_plantex/produtos">Produtos</a></li>
          </ul>
        </nav>
      </header>

      <!-- Main Content -->
      <main class="container">
        <h1>Criar Categoria</h1>

        <form action="./categorias" method="post" class="form-box">
          <label for="nome">Nome:</label>
          <input type="text" name="nome" id="nome" required>

          <label for="descricao">Descrição:</label>
          <textarea name="descricao" id="descricao" rows="3" required></textarea>

          <button type="submit" class="btn">Salvar Categoria</button>
        </form>

        <a href="/legado_plantex/categorias" class="btn" style="margin-top: 1rem;">← Voltar para categorias</a>
      </main>

      <footer>
        Plantex - Versão legado </footer>
    </body>

    </html>