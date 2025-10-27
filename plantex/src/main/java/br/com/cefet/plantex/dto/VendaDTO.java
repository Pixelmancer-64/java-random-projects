package br.com.cefet.plantex.dto;

import java.util.Date;

public class VendaDTO {
    private Integer id;
    private Date data;
    private double desconto;
    private ItemVendaDTO[] itensVenda;
    public VendaDTO(Integer id, Date data, double desconto, ItemVendaDTO[] itensVenda) {
        this.id = id;
        this.data = data;
        this.desconto = desconto;
        this.itensVenda = itensVenda;
    }
    public VendaDTO() {
    }
    public Date getData() {
        return data;
    }
    public void setData(Date data) {
        this.data = data;
    }
    public double getDesconto() {
        return desconto;
    }
    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }
    public ItemVendaDTO[] getItensVenda() {
        return itensVenda;
    }
    public void setItensVenda(ItemVendaDTO[] itensVenda) {
        this.itensVenda = itensVenda;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

}
