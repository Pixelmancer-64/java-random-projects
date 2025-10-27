<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <%@ page
      import="jakarta.servlet.http.HttpSession, br.cefet.legado.plantex.model.Usuario, jakarta.servlet.http.Cookie" %>

      <% Usuario usuario=(Usuario) session.getAttribute("usuario"); String corTexto="#2e4e2a" ; // fallback text color
        (dark green) String corFundo="#f1fdf2" ; // fallback background color (light solarpunk) Cookie[]
        cookies=request.getCookies(); if (cookies !=null) { for (Cookie e : cookies) { if
        ("corTexto".equals(e.getName())) { corTexto=e.getValue(); } else if ("corFundo".equals(e.getName())) {
        corFundo=e.getValue(); } } } %>


        <!DOCTYPE html>
        <html lang="pt-br">

        <head>
          <meta charset="UTF-8">
          <meta http-equiv="X-UA-Compatible" content="IE=edge">
          <meta name="viewport" content="width=device-width, initial-scale=1.0">
          <title>Menu Principal • legado_plantex</title>

          <link rel="stylesheet" href="/legado_plantex/public/styles.css">
          <style>
            body {
              color: <%=corTexto %> !important;
              background-color: <%=corFundo %> !important;
            }

            h1,
            h2,
            h3,
            h4 {
              color: <%=corTexto %> !important;

            }
          </style>


        </head>

        <body>
          <!-- Navbar -->
          <header>
            <nav class="navbar">
              <div class="logo">Plantex</div>
              <ul class="nav-links">
                <li><a href="/legado_plantex/produtos">Produtos</a></li>
                <li><a href="/legado_plantex/categorias">Categorias</a></li>
                <li><a href="/legado_plantex/">Sair</a></li>
              </ul>
            </nav>
          </header>

          <!-- Main content -->
          <main class="container">
            <h1>🌼 Menu Principal</h1>

            <% if (usuario !=null) { %>
              <p>Bem-vindo, <strong>
                  <%= usuario.getNome() %>
                </strong>!</p>
              <% } %>

                <section style="margin-top: 2rem;">
                  <h2>Gerenciar Categorias</h2>
                  <div class="link-list">
                    <a class="btn" href="/legado_plantex/categoriafrm.jsp">Registrar Categoria</a>
                    <a class="btn" href="/legado_plantex/categorias">Listar Categorias</a>
                  </div>

                  <h2 style="margin-top: 2rem;">Gerenciar Produtos</h2>
                  <div class="link-list">
                    <a class="btn" href="/legado_plantex/produtoslegado">Ver Produtos</a>
                    <a class="btn" href="/legado_plantex/produtoslegado/criar">Criar Produto</a>

                  </div>

                  <h2 style="margin-top: 2rem;">Listagens JSON</h2>
                  <div class="link-list">
                    <a class="btn" href="/legado_plantex/produtolistarjson.jsp">Listar Produtos (JSON)</a>
                    <a class="btn" href="/legado_plantex/produtos/criar">Criar Produto (JSON)</a>
                  </div>
                </section>
          </main>

          <footer>
            Plantex - Versão legado </footer>
        </body>

        </html>