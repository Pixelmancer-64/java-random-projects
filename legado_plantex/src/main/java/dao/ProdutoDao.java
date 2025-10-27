package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Produto;

public class ProdutoDao {

    public void inserir(Produto produto) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "insert into Produto(nome, descricao, valor_custo, preco, estoque, categoria_id) "
                   + "values(?,?,?,?,?,?)";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, produto.getNome());
        stmt.setString(2, produto.getDescricao());
        stmt.setDouble(3, produto.getValorCusto());
        stmt.setDouble(4, produto.getPreco());
        stmt.setInt(5, produto.getEstoque());
        stmt.setInt(6, produto.getCategoria().getId());
        stmt.execute();
        stmt.close();
        con.close();
    }

    public void alterar(Produto produto) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "update Produto set nome = ?, descricao = ?, valor_custo = ?, preco = ?, estoque = ?, categoria_id = ? "
                   + "where id = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, produto.getNome());
        stmt.setString(2, produto.getDescricao());
        stmt.setDouble(3, produto.getValorCusto());
        stmt.setDouble(4, produto.getPreco());
        stmt.setInt(5, produto.getEstoque());
        stmt.setInt(6, produto.getCategoria().getId());
        stmt.setInt(7, produto.getId());
        stmt.execute();
        stmt.close();
        con.close();
    }

    public List<Produto> listar(String nome) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "select id, nome, descricao, valor_custo, preco, estoque, categoria_id "
                   + "from Produto where nome like ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, "%" + nome + "%");
        ResultSet rs = stmt.executeQuery();

        List<Produto> produtos = new ArrayList<>();
        CategoriaDao catDao = new CategoriaDao();

        while (rs.next()) {
            Produto produto = new Produto();
            produto.setId(rs.getInt("id"));
            produto.setNome(rs.getString("nome"));
            produto.setDescricao(rs.getString("descricao"));
            produto.setValorCusto(rs.getDouble("valor_custo"));
            produto.setPreco(rs.getDouble("preco"));
            produto.setEstoque(rs.getInt("estoque"));
            produto.setCategoria(catDao.listarUm(rs.getInt("categoria_id")));
            produtos.add(produto);
        }

        rs.close();
        stmt.close();
        con.close();
        return produtos;
    }

    public void excluir(int id) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "delete from Produto where id = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.execute();
        stmt.close();
        con.close();
    }

    public Produto listarUm(int id) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "select id, nome, descricao, valor_custo, preco, estoque, categoria_id "
                   + "from Produto where id = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        Produto produto = null;
        if (rs.next()) {
            CategoriaDao catDao = new CategoriaDao();
            produto = new Produto();
            produto.setId(rs.getInt("id"));
            produto.setNome(rs.getString("nome"));
            produto.setDescricao(rs.getString("descricao")); // fixed typo from "desricao"
            produto.setValorCusto(rs.getDouble("valor_custo"));
            produto.setPreco(rs.getDouble("preco")); // was using valor_custo incorrectly
            produto.setEstoque(rs.getInt("estoque"));
            produto.setCategoria(catDao.listarUm(rs.getInt("categoria_id")));
        }

        rs.close();
        stmt.close();
        con.close();
        return produto;
    }

    public List<Produto> listarPorCategoria(int categoriaId) throws SQLException {
    List<Produto> produtos = new ArrayList<>();

    String sql = "SELECT id, categoria_id, fornecedor_id, custo, preco, descricao, estoque FROM Produto WHERE categoria_id = ?";
    Connection con = ConnectionFactory.getConnection();
    PreparedStatement stmt = con.prepareStatement(sql);
    stmt.setInt(1, categoriaId);
    ResultSet rs = stmt.executeQuery();

    while (rs.next()) {
        Produto p = new Produto();
        p.setId(rs.getInt("id"));
        // você deve buscar e setar categoria e fornecedor usando seus respectivos DAOs
        p.setValorCusto(rs.getDouble("valor_custo"));
        p.setPreco(rs.getDouble("preco"));
        p.setDescricao(rs.getString("descricao"));
        p.setEstoque(rs.getInt("estoque"));
        produtos.add(p);
    }

    rs.close();
    stmt.close();
    con.close();

    return produtos;
}

}
