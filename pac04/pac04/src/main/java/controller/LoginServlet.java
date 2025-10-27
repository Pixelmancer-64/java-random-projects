package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.Usuario;
import org.mindrot.jbcrypt.BCrypt;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String next = null;
        String msg = null;
        String tokenId = null;
        HttpSession session = null;
        Usuario usuario = null;
        
        // Extrair os dados em texto do formulário(\index.jsp) de login
        String loginTxt = request.getParameter("login");
        String senhaTxt = request.getParameter("senha");
        
        // Pegar o Usuário na Session
        session = request.getSession();
        usuario = (Usuario) session.getAttribute("usuario");
        
        if(usuario == null){
            next = "/index.jsp";
            msg = "Login inválido. Faça novamente o seu registro!";
        } else{
            if (usuario.getLogin().equals(loginTxt) && BCrypt.checkpw(senhaTxt, usuario.getSenhaHash())){
                tokenId = java.util.UUID.randomUUID().toString();   
                next = "/cliente/index.jsp";    
            }
            else{
                next = "/index.jsp";
                msg = "Login inválido tente novamente!";
         }
        }
        session.setAttribute("tokenId", tokenId);
        request.setAttribute("msg",msg);
      	RequestDispatcher rd = request.getRequestDispatcher(next);
		rd.forward(request, response);
    }



}
