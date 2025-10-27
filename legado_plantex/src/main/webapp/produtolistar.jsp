<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>



        <!DOCTYPE html>
        <html lang="pt-BR">

        <head>
            <meta charset="UTF-8">
            <title>Lista de Produtos</title>
            <link rel="stylesheet" href="/legado_plantex/public/styles.css">

        </head>

        <body>
            <header>
                <nav class="navbar">
                    <div class="logo">Plantex</div>
                    <ul class="nav-links">
                        <li><a href="/legado_plantex/menu.jsp">Início</a></li>
                        <li><a href="/legado_plantex/produtos">Produtos</a></li>
                    </ul>
                </nav>
            </header>

            <main class="container">
                <h1>Lista de Produtos</h1>

                <form id="form-busca" method="get" class="search-form">
                    <input type="text" name="q" id="q" placeholder="Buscar por nome">
                    <button type="submit">Buscar</button>
                </form>

                <table id="tabela">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nome</th>
                            <th>Custo</th>
                            <th>Preço sugerido</th>
                            <th>Categoria</th>
                            <th>Ação</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="p" items="${produtos}">
                            <tr>
                                <td>${p.id}</td>
                                <td>${p.nome}</td>
                                <td>${p.getValorCusto()}</td>
                                <td>${p.getPreco()}</td>
                                <td>${p.categoria.getNome()}</td>
                                <td><button class="deletar-btn" value="${p.id}">Deletar</button></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <div class="create-btn-container">
                    <a href="/legado_plantex/produtoslegado/criar" class="create-btn">+ Criar Produto</a>
                </div>
            </main>

            <script>
                document.querySelectorAll('.deletar-btn').forEach(btn => {
                    btn.addEventListener('click', (evt) => {
                        const value = evt.target.value;
                        const url = "/legado_plantex/produtoslegado?id=" + encodeURIComponent(value);
                        fetch(url, { method: "DELETE" }).then(() => location.reload());
                    });
                });
            </script>
        </body>

        </html>