package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Categoria;

public class CategoriaDao {

    public void inserir(Categoria categoria) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "INSERT INTO Categoria(nome, descricao) VALUES(?, ?)";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, categoria.getNome());
        stmt.setString(2, categoria.getDescricao());
        stmt.execute();
        stmt.close();
        con.close();
    }

    public void apagar(Categoria categoria) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "DELETE FROM Categoria WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, categoria.getId());
        stmt.execute();
        stmt.close();
        con.close();
    }

    public void alterar(Categoria categoria) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "UPDATE Categoria SET nome = ?, descricao = ? WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, categoria.getNome());
        stmt.setString(2, categoria.getDescricao());
        stmt.setInt(3, categoria.getId());
        stmt.execute();
        stmt.close();
        con.close();
    }

    public Categoria listarUm(int id) throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "SELECT id, nome, descricao FROM Categoria WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        Categoria categoria = null;
        if (rs.next()) {
            categoria = new Categoria();
            categoria.setId(rs.getInt("id"));
            categoria.setNome(rs.getString("nome"));
            categoria.setDescricao(rs.getString("descricao"));
        }

        rs.close();
        stmt.close();
        con.close();
        return categoria;
    }

    public List<Categoria> listarTodos() throws SQLException {
        Connection con = ConnectionFactory.getConnection();
        String sql = "SELECT id, nome, descricao FROM Categoria";
        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<Categoria> categorias = new ArrayList<>();

        while (rs.next()) {
            Categoria categoria = new Categoria();
            categoria.setId(rs.getInt("id"));
            categoria.setNome(rs.getString("nome"));
            categoria.setDescricao(rs.getString("descricao"));
            categorias.add(categoria);
        }

        rs.close();
        stmt.close();
        con.close();

        return categorias;
    }
}
