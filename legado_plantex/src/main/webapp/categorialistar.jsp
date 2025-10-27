<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>





    <!DOCTYPE html>
    <html lang="pt-BR">

    <head>
      <meta charset="UTF-8">
      <title>Listar Categorias • legado_plantex</title>
      <link rel="stylesheet" href="/legado_plantex/public/styles.css">


    </head>

    <body>
      <!-- Navbar -->
      <header>
        <nav class="navbar">
          <div class="logo">Plantex</div>
          <ul class="nav-links">
            <li><a href="/legado_plantex/index.jsp">Início</a></li>
            <li><a href="/legado_plantex/produtos">Produtos</a></li>
            <li><a href="/legado_plantex/categorias">Categorias</a></li>
          </ul>
        </nav>
      </header>

      <!-- Main Content -->
      <main class="container">
        <h1>🌼 Lista de Categorias</h1>

        <table id="tabela">
          <thead>
            <tr>
              <th>ID</th>
              <th>Nome</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="cat" items="${categorias}">
              <tr>
                <td>${cat.id}</td>
                <td>${cat.nome}</td>
              </tr>
            </c:forEach>
          </tbody>
        </table>

        <a href="/legado_plantex/categoriafrm.jsp" class="create-btn">+ Nova Categoria</a>
      </main>

      <footer>
        Plantex - Versão legado </footer>
    </body>

    </html>