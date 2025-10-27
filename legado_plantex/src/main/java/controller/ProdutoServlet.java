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
import dao.ProdutoDao;
import model.Categoria;
import model.Produto;

@WebServlet("/produtoslegado")
public class ProdutoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ProdutoServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String query = request.getParameter("q");
        if (query == null) {
            query = "";
        }
        ProdutoDao prodDao = new ProdutoDao();
        List<Produto> produtos = null;
        try {
            produtos = prodDao.listar(query); // Método para listar produtos com o nome passado
        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("produtos", produtos);
        RequestDispatcher rd = request.getRequestDispatcher("produtolistar.jsp");
        rd.forward(request, response);

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String descricao = request.getParameter("descricao");

        double valor_custo = Double.valueOf(request.getParameter("valor_custo"));
        double preco = Double.valueOf(request.getParameter("preco"));

        int estoque = Integer.valueOf(request.getParameter("estoque"));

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
        produto.setDescricao(descricao);

        produto.setValorCusto(valor_custo);
        produto.setPreco(preco);
        produto.setEstoque(estoque);

        produto.setCategoria(categoria);

        ProdutoDao pDao = new ProdutoDao();
        try {
            pDao.inserir(produto);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        response.sendRedirect("/legado_plantex/produtos");

    }

    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.valueOf(request.getParameter("id"));

        ProdutoDao pDao = new ProdutoDao();

        try {
            pDao.excluir(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
