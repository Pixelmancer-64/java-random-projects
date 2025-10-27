<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<meta charset="UTF-8">
<title>Registrar Produto</title>
</head>
<body>
	<form action="/sisvenda/produtos" method="post">
		Nome: <input type="text" name="nome"> <br> 
		R$: <input type="text" name="valor"> <br> 
		Categoria: <select name="idCategoria">
			<c:forEach var="categoria" items="${categorias}">
				<option value="${categoria.id}">${categoria.nome}</option>
			</c:forEach>
					</select> <br> 
		<input type="submit">
	</form>


</body>
</html>