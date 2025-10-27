<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="jakarta.servlet.http.HttpSession, jakarta.servlet.http.Cookie, model.Usuario" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menu  - ADM </title>
</head>
<body>
<p> Menu - Cliente</p>
<%
    // Pegar o tokenId, nome e usuario da Session (Atenção aos casts)
    String tokenId = (String) session.getAttribute("tokenId");
    String nome=  (String) session.getAttribute("nome");
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    
    // Pegar a cor no cookie 
    String cor = null;
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
         for (Cookie cookie : cookies) {
             if (cookie.getName().equals("cor")) {
                cor = cookie.getValue();
                 break;
            }
         }
    
        }
    out.println("<p> nome: " + nome + "</p>");
    out.println("<p> Token ID: " + tokenId + "</p>");
    out.println("<p> Cor: " + cor + "</p>");
    out.println("<p> Senha Session: " + usuario.getSenhaHash() + "</p>");
%>

</body>
</html>