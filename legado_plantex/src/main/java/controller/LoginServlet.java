package controller;

import dao.UsuarioDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        session.invalidate();
        RequestDispatcher rd = request.getRequestDispatcher("/legado_plantex/index.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tokenId = null;
        HttpSession session = request.getSession();
        Usuario usuario = null;

        String loginTxt = request.getParameter("login");
        String senhaTxt = request.getParameter("senha");

        UsuarioDao usuarioDao = new UsuarioDao();
        try {
            usuario = usuarioDao.buscarPorLogin(loginTxt);
        } catch (SQLException e) {
            usuario = null;
        }

        if (usuario != null && BCrypt.checkpw(senhaTxt, usuario.getSenhaHash())) {
            tokenId = java.util.UUID.randomUUID().toString();
            usuario.setSenhaHash(null);

            Cookie cookieCorFundo = new Cookie("corFundo", usuario.getCorFundo());
            cookieCorFundo.setMaxAge(86400); // 1 dia
            cookieCorFundo.setPath("/");
            response.addCookie(cookieCorFundo);

            Cookie cookieCorTexto = new Cookie("corTexto", usuario.getCorTexto());
            cookieCorTexto.setMaxAge(86400);
            cookieCorTexto.setPath("/");
            response.addCookie(cookieCorTexto);

            session.setAttribute("tokenId", tokenId);
            session.setAttribute("usuario", usuario);

            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("OK");

        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Login inválido!");
        }
    }

}
