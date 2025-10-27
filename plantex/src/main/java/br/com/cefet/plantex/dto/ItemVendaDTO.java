package br.com.cefet.plantex.dto;

public class ItemVendaDTO {

    private Integer id;
    private int quantidade;
    private double valorPago;

    private ProdutoDTO produtoDTO;
    private VendaDTO venda;

    private String nome;
    private String descricao;

    public ItemVendaDTO() {
    }

    public ItemVendaDTO(Integer id, int quantidade, double valorPago, ProdutoDTO produtoDTO, VendaDTO venda,
                        String nome, String descricao) {
        this.id = id;
        this.quantidade = quantidade;
        this.valorPago = valorPago;
        this.produtoDTO = produtoDTO;
        this.venda = venda;
        this.nome = nome;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValorPago() {
        return valorPago;
    }

    public void setValorPago(double valorPago) {
        this.valorPago = valorPago;
    }

    public ProdutoDTO getProdutoDTO() {
        return produtoDTO;
    }

    public void setProdutoDTO(ProdutoDTO produtoDTO) {
        this.produtoDTO = produtoDTO;
    }

    public VendaDTO getVenda() {
        return venda;
    }

    public void setVenda(VendaDTO venda) {
        this.venda = venda;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
