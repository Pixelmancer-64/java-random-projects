package model;

import java.util.List;

public class Produto {
	private int id;
	private String nome;
	private String descricao;
	private double valor_custo;
	private double preco;
	private int estoque;
	private Categoria categoria;

	// TODO: Fornecedor

	public Produto() {

	}

	public Produto(int id) {
		this.id = id;
	}

	public Produto(int id, String nome, String descricao, double valor_custo, double preco, int estoque,
			Categoria categoria) {
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.valor_custo = valor_custo;
		this.preco = preco;
		this.estoque = estoque;
		this.categoria = categoria;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return this.id;
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Categoria getCategoria() {
		return this.categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public String getDescricao() {
		return this.descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Double getValorCusto() {
		return this.valor_custo;
	}

	public void setValorCusto(Double valor_custo) {
		this.valor_custo = valor_custo;
	}

	public Double getPreco() {
		return this.preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return this.estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}

	public double gerarPrecoSugerido(List<Produto> produtosDaMesmaCategoria) throws Exception{
		if (produtosDaMesmaCategoria == null || produtosDaMesmaCategoria.isEmpty()) {
			throw new Exception("Nenhum produto relacionado fornecido para cálculo.");
		}

		double somaMargens = 0;
		int count = 0;
		for (Produto p : produtosDaMesmaCategoria) {
			if (p.getValorCusto() > 0 && p.getId() != this.id) {
				double margem = (p.getPreco() - p.getValorCusto()) / p.getValorCusto();
				// Considerar somente margens diferentes de zero
				if (margem != 0) {
					somaMargens += margem;
					count++;
				}
			}
		}

		double mediaMargem = somaMargens / count;

		if (mediaMargem < 0) {
			throw new Exception("Margem média negativa detectada: risco de prejuízo.");
		}

		if (mediaMargem == 0) {
			throw new Exception("Margem média zero detectada: não há lucro para cálculo.");
		}

		return this.valor_custo * (1 + mediaMargem);
	}

}
