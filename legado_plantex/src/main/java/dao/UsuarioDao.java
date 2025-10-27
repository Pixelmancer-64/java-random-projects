package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Usuario;

public class UsuarioDao {

    private Connection con;

    public UsuarioDao() {
        con = ConnectionFactory.getConnection();
    }

    public void inserir(Usuario usuario) throws SQLException {
        String sql = "insert into usuario(nome,login, senha, corTexto, corFundo) values(?,?,?,?,?)";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, usuario.getNome());
        stmt.setString(2, usuario.getLogin());
        stmt.setString(3, usuario.getSenhaHash());
        stmt.setString(4, usuario.getCorTexto());
        stmt.setString(5, usuario.getCorFundo());

        stmt.execute();
        stmt.close();
        con.close();
    }

    public Usuario buscarPorLogin(String login) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE login = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, login);
        Usuario usuario = null;


        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            usuario = new Usuario();
            usuario.setId(rs.getInt("id"));
            usuario.setNome(rs.getString("nome"));
            usuario.setLogin(rs.getString("login"));
            usuario.setSenhaHash(rs.getString("senha"));

            usuario.setCorTexto(rs.getString("corTexto"));
            usuario.setCorFundo(rs.getString("corFundo"));


        }
        return usuario;
    }

}
