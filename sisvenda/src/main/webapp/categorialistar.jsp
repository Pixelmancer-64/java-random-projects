<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="pt">
<head>
<meta charset="UTF-8">
<title>Listar Categoria</title>
</head>
<body>
<c:forEach var="cat" items="${categorias}">
	<p> ${cat.id} - ${cat.nome} </p>
</c:forEach>


</body>
</html>