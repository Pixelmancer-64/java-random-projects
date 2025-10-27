<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="jakarta.servlet.http.HttpSession, jakarta.servlet.http.Cookie" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menu  - ADM </title>
</head>
<body>
<p> Menu ADM </p>
<%
    // Pegar a senha salvo na sesssion
    String senhaSalva = (String) session.getAttribute("senha");
        
    // Pegar o login salvo no cookie 
    String loginSalvo = null;
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
         for (Cookie cookie : cookies) {
             if (cookie.getName().equals("login")) {
                loginSalvo= cookie.getValue();
                 break;
            }
         }
        }
    out.println("Login: " + loginSalvo);
    out.println("<br>");
    out.println("Senha: " + senhaSalva);
%>

</body>
</html>