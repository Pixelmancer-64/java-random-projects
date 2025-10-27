package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/usuario")
public class RegistrarUsuarioSerlet extends HttpServlet {

 @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       
        // Extrair as informações do formulário (resitro.jsp) como texto
        String loginTxt = request.getParameter("login");
        String nomeTxt = request.getParameter("nome");
        String senhaTxt = request.getParameter("senha");
        String corTxt = request.getParameter("cor");
        String msg = null;
        
        // Criptografar a Senha
        String senhaHash = BCrypt.hashpw(senhaTxt, BCrypt.gensalt());

        //Instanciar um  Login
        Usuario usuario = new Usuario(nomeTxt, loginTxt, senhaHash);

        // Salvar a cor do usuário no cookie
        Cookie cookie1 = new Cookie("cor",corTxt);
        cookie1.setMaxAge(60*60*24*31*12);
        response.addCookie(cookie1);

        //Salvar o nome do usuario na session
        //Salvar o objeto usuário na session comm senha (Má prática)
        HttpSession session = request.getSession();
        session.setAttribute("nome", usuario.getNome());
        session.setAttribute("usuario", usuario);
        msg = "Usuário registrado com sucesso!";
        
        //Voltar para o menu        
        request.setAttribute("msg", msg);
        RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
        rd.forward(request, response);
    }

}
