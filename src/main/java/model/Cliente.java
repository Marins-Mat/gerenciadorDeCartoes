package model;

public class Cliente {
	private int cod_cliente;
	private String nome_cliente;
	private String cpf;
	private int cod_endereco;
	
	
	public Cliente() {}
	
	public Cliente(int cod_cliente, String nome_cliente, String cpf, int cod_endereco) {
		this.cod_cliente = cod_cliente;
		this.nome_cliente = nome_cliente;
		this.cpf = cpf;
		this.cod_endereco = cod_endereco;
	}
	
	
	
	public int getCod_cliente() {
		return cod_cliente;
	}
	public void setCod_cliente(int cod_cliente) {
		this.cod_cliente = cod_cliente;
	}
	public String getNome_cliente() {
		return nome_cliente;
	}
	public void setNome_cliente(String nome_cliente) {
		this.nome_cliente = nome_cliente;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public int getCod_endereco() {
		return cod_endereco;
	}

	public void setCod_endereco(int cod_endereco) {
		this.cod_endereco = cod_endereco;
	}
	
	
}
