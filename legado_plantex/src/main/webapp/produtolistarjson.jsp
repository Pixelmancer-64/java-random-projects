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
                <h1>Listar Produtos - JSON </h1>

                <input type="text" name="q" id="q" placeholder="Buscar por nome">
                <button type="button" id="search">Buscar</button>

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

                    </tbody>
                </table>

                <div class="create-btn-container">
                    <a href="/legado_plantex/produtos/criar" class="create-btn">+ Criar Produto</a>
                </div>
            </main>

            <script>
                function addDeletarListeners() {
                    document.querySelectorAll('.deletar-btn').forEach(btn => {
                        btn.addEventListener('click', (evt) => {
                            const value = evt.target.value;
                            const url = "/legado_plantex/produtos?id=" + encodeURIComponent(value);
                            fetch(url, { method: "DELETE" }).then(() => location.reload());
                        });
                    });
                }

                async function searchProdutos(string) {
                    const response = await fetch("/legado_plantex/produtos?q=" + encodeURIComponent(string));

                    if (!response.ok) {
                        alert("Erro ao buscar produtos");
                        return;
                    }

                    const produtos = await response.json();
                    const tbody = document.querySelector("tbody");

                    tbody.innerHTML = produtos.map(function (p) {
                        return "<tr>" +
                            "<td>" + p.id + "</td>" +
                            "<td>" + p.nome + "</td>" +
                            "<td>" + p['valor_custo'] + "</td>" +
                            "<td>" + p.preco + "</td>" +
                            "<td>" + p.categoria.nome + "</td>" +
                            "<td><button class='deletar-btn' value='" + p.id + "'>Deletar</button></td>" +
                            "</tr>";
                    }).join("");

                    addDeletarListeners()
                }

                document.addEventListener('DOMContentLoaded', () => {
                    searchProdutos("");

                    document.querySelector('#search').addEventListener('click', () => {
                        const query = document.querySelector('#q').value;
                        searchProdutos(query);
                    });
                });
            </script>

        </body>

        </html>