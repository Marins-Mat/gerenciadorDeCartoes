package model;

public class Produto {
	
	private int cod_produto;
	private String nome_produto;
	private double valor_produto;
	
	
	
	
	public Produto() {}
	
	
	
	public Produto(int cod_produto, String nome_produto, double valor_produto) {
		super();
		this.cod_produto = cod_produto;
		this.nome_produto = nome_produto;
		this.valor_produto = valor_produto;
	}

	public int getCod_produto() {
		return cod_produto;
	}
	public void setCod_produto(int cod_produto) {
		this.cod_produto = cod_produto;
	}
	public String getNome_produto() {
		return nome_produto;
	}
	public void setNome_produto(String nome_produto) {
		this.nome_produto = nome_produto;
	}
	public double getValor_produto() {
		return valor_produto;
	}
	public void setValor_produto(double valor_produto) {
		this.valor_produto = valor_produto;
	}
	
	
}
