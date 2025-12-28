package DTO;

import model.Produto;

public class ProdutoDto {
	
	public int cod_produto;
	public String nome_produto;
	public double valor_produto;
	public boolean ativo;
	public ProdutoDto() {}
	
	public ProdutoDto(int cod_produto, String nome_produto, double valor_produto, boolean ativo) {
		this.cod_produto = cod_produto;
		this.nome_produto = nome_produto;
		this.valor_produto = valor_produto;
		this.ativo = ativo;
	}
	
	
	public ProdutoDto(Produto prod) {
		this.cod_produto = prod.getCod_produto();
		this.nome_produto = prod.getNome_produto();
		this.valor_produto = prod.getValor_produto();
		
	}
	
	
	
	
}
