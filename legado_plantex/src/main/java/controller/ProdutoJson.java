package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import dao.CategoriaDao;
import dao.ProdutoDao;
import model.Categoria;
import model.Produto;

@WebServlet("/produtos")
public class ProdutoJson extends HttpServlet {

    public ProdutoJson() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String query = request.getParameter("q");
        String json;

        if (query == null || query.isEmpty()) {
            query = "";
        }

        PrintWriter out = response.getWriter();

        json = buscarVarios(query);
        out.print(json);
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");

        try {
            // BufferedReader reader = request.getReader();
            Gson gson = new Gson();

            BufferedReader reader = request.getReader();
            StringBuilder jsonBody = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBody.append(line);
            }

            JsonObject json = gson.fromJson(jsonBody.toString(), JsonObject.class);

            Produto produto = new Produto();
            CategoriaDao catDao = new CategoriaDao();

            produto.setNome(json.get("nome").getAsString());
            produto.setDescricao(json.get("descricao").getAsString());
            produto.setValorCusto(json.get("valorCusto").getAsDouble()); // corrected
            produto.setPreco(json.get("preco").getAsDouble());
            produto.setEstoque(json.get("estoque").getAsInt());

            JsonObject categoriaJson = json.getAsJsonObject("categoria");
            int categoriaId = categoriaJson.get("id").getAsInt();
            Categoria categoria = catDao.listarUm(categoriaId);
            produto.setCategoria(categoria);

            ProdutoDao pDao = new ProdutoDao();
            pDao.inserir(produto);

            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().write("{\"mensagem\":\"Success\"}");

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error\"}");
        }
    }

    private String buscarVarios(String query) {
        ProdutoDao prodDao = new ProdutoDao();
        List<Produto> produtos = null;
        try {
            produtos = prodDao.listar(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        Gson gson = new Gson();
        String json = gson.toJson(produtos);
        return json;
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

    @Override // não implementado ainda
    protected void doPut(HttpServletRequest request, HttpServletResponse response) {
    }
}