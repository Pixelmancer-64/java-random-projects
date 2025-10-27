package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.CategoriaDao;
import model.Categoria;

@WebServlet("/produtos/criar")
public class ProdutoJsonCreateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ProdutoJsonCreateServlet() {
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
        RequestDispatcher rd = request.getRequestDispatcher("../produtocriarjson.jsp");
        rd.forward(request, response);

    }

}