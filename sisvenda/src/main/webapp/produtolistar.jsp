<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Lista de Produtos</title>
</head>
<body>
    <h1>Produtos</h1>
    <form id="form-busca" method="get" action="/sisvenda/produtos">
        <input type="text" name="q" id="q" placeholder="Buscar por nome">
        <input type="hidden" name="next" value="produtolistar.jsp">
        <button type="submit">Buscar</button>
    </form>
    <table id="tabela">
            <tr>
                <td>ID</td>
                <td>Nome</td>
                <td>Valor</td>
                <td>Categoria</td>
            </tr>
       
            <c:forEach var="p" items="${produtos}">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.nome}</td>
                    <td>${p.valor}</td>
                    <td>${p.categoria.nome}</td>
                </tr>    
            </c:forEach>  
    </table>
</body>
</html>