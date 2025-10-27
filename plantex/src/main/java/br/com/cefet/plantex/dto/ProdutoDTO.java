package br.com.cefet.plantex.dto;

public class ProdutoDTO {

    private Integer id;
    private CategoriaDTO categoria;
    private FornecedorDTO fornecedor;
    private double custo;
    private double preco;
    private String nome;
    private String descricao;

    private int estoque;

    public ProdutoDTO(Integer id, CategoriaDTO categoria, FornecedorDTO fornecedor, double custo, double preco,
            String nome, String descricao, int estoque) {
        this.id = id;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
        this.custo = custo;
        this.preco = preco;
        this.nome = nome;
        this.descricao = descricao;
        this.estoque = estoque;
    }

    public ProdutoDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CategoriaDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaDTO categoria) {
        this.categoria = categoria;
    }

    public FornecedorDTO getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(FornecedorDTO fornecedor) {
        this.fornecedor = fornecedor;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
