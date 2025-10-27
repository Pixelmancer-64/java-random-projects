<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>






    <!DOCTYPE html>
    <html lang="pt-BR">

    <head>
      <meta charset="UTF-8">
      <title>Registrar Produto • legado_plantex</title>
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
        <h1>Registrar Produto - JSON</h1>

        <form class="form-box">
          <label for="nome">Nome:</label>
          <input type="text" name="nome" id="nome" required>

          <label for="valor_custo">Valor de Custo (R$):</label>
          <input type="number" step="0.01" name="valor_custo" id="valor_custo" required>

          <label for="preco">Preço Sugerido (R$):</label>
          <input type="number" step="0.01" name="preco" id="preco" required>

          <label for="descricao">Descrição:</label>
          <textarea name="descricao" id="descricao" rows="3"></textarea>

          <label for="estoque">Estoque:</label>
          <input type="number" name="estoque" id="estoque" required>

          <label for="idCategoria">Categoria:</label>
          <select name="idCategoria" id="idCategoria" required>
            <option value="" disabled selected>Escolha uma categoria</option>
            <c:forEach var="categoria" items="${categorias}">
              <option value="${categoria.id}">${categoria.nome}</option>
            </c:forEach>
          </select>

          <button type="submit" class="btn">Cadastrar Produto</button>
        </form>

        <a href="/legado_plantex/produtos" class="btn" style="margin-top: 1rem;">← Voltar para produtos</a>
      </main>

      <footer>
        Plantex - Versão legado </footer>

      <script>
        document.querySelector('form').addEventListener('submit', async (e) => {
          e.preventDefault();

          const data = {
            nome: document.querySelector('#nome').value,
            valorCusto: parseFloat(document.querySelector('#valor_custo').value),
            preco: parseFloat(document.querySelector('#preco').value),
            descricao: document.querySelector('#descricao').value,
            estoque: parseInt(document.querySelector('#estoque').value),
            categoria: {
              id: parseInt(document.querySelector('#idCategoria').value)
            }
          };

          try {
            const response = await fetch("/legado_plantex/produtos", {
              method: "POST",
              headers: {
                "Content-Type": "application/json"
              },
              body: JSON.stringify(data)
            });

            if (response.ok) {
              alert("Produto cadastrado com sucesso!");
              window.location.href = "/legado_plantex/produtolistarjson.jsp";
            } else {
              alert("Erro resposta");
            }
          } catch (err) {
            alert("Erro backend.");
          }
        });
      </script>

    </body>

    </html>