package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.CategoriaDao;
import model.Categoria;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/categorias")
public class CategoriaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CategoriaServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CategoriaDao catDao = new CategoriaDao();
        List<Categoria> categorias = null;
        try {
            categorias = catDao.listarTodos();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("categorias", categorias);
        RequestDispatcher rd = request.getRequestDispatcher("categorialistar.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String descricao = request.getParameter("descricao");

        Categoria categoria = new Categoria();
        categoria.setNome(nome);
        categoria.setDescricao(descricao);

        CategoriaDao cDao = new CategoriaDao();
        try {
            cDao.inserir(categoria);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

}
