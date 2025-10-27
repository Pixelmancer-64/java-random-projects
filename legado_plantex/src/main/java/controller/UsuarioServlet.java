package controller;

import dao.UsuarioDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/usuario")
public class UsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Extrair as informações do formulário (resitro.jsp) como texto
        String loginTxt = request.getParameter("login");
        String nomeTxt = request.getParameter("nome");
        String senhaTxt = request.getParameter("senha");

        String corTexto = request.getParameter("corTexto");
        String corFundo = request.getParameter("corFundo");

        String msg = null;

        // Criptografar a Senha
        String senhaHash = BCrypt.hashpw(senhaTxt, BCrypt.gensalt());

        // Instanciar um Login
        Usuario usuario = new Usuario(nomeTxt, loginTxt, senhaHash, corTexto, corFundo);

        // Salvando um usuario do BD
        UsuarioDao uDao = new UsuarioDao();
        try {
            uDao.inserir(usuario);
            msg = "Usuário salvo. Faça o login!";
        } catch (SQLException e) {
            msg = "Erro ao inserir o Usuário. Tente novamente!";
        }

        // Voltar para o menu
        request.setAttribute("msg", msg);
        RequestDispatcher rd = request.getRequestDispatcher("/registrar.jsp");
        rd.forward(request, response);
    }

}
