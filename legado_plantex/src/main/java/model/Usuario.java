package model;

public class Usuario {
    private int id;
    private String nome;
    private String login;
    private String senhaHash;

    private String corTexto;
    private String corFundo;

    // Construtor
    public Usuario(String nome, String login, String senhaHash, String corTexto, String corFundo) {
        this.nome = nome;
        this.login = login;
        this.senhaHash = senhaHash;

        this.corTexto = corTexto;
        this.corFundo = corFundo;

    }

    public Usuario() {
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCorTexto(String corTexto) {
        this.corTexto = corTexto;
    }

    public void setCorFundo(String corFundo) {
        this.corFundo = corFundo;
    }

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getLogin() {
        return this.login;
    }

    public String getSenhaHash() {
        return this.senhaHash;
    }

    public String getCorTexto() {
        return this.corTexto;
    }

    public String getCorFundo() {
        return this.corFundo;
    }

}
