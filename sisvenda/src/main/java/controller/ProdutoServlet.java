package br.cefet.sisvenda.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import br.cefet.sisvenda.dao.CategoriaDao;
import br.cefet.sisvenda.dao.ProdutoDao;
import br.cefet.sisvenda.model.Categoria;
import br.cefet.sisvenda.model.Produto;



@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ProdutoServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String query = request.getParameter("q");
        String next = request.getParameter("next");
        ProdutoDao prodDao = new ProdutoDao();
        List<Produto> produtos = null;
        try {
            produtos = prodDao.listar(query); // Método para listar produtos com o nome passado
        } catch (SQLException e) {
            e.printStackTrace();
        }

      	request.setAttribute("produtos",produtos);
		RequestDispatcher rd = request.getRequestDispatcher(next);
		rd.forward(request, response);
    
    }

protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        float valor = Float.valueOf(request.getParameter("valor"));
        int id = Integer.valueOf(request.getParameter("idCategoria"));
        CategoriaDao catDao = new CategoriaDao();
        Categoria categoria = null;
        try {
            categoria = catDao.listarUm(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setValor(valor);
        produto.setCategoria(categoria);

        ProdutoDao pDao = new ProdutoDao();
        try {
            pDao.inserir(produto);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



}
    
