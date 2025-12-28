package DTO;

import model.Cliente;

public class ClienteDTO {
	public int cod_cliente;
	public String nome_cliente;
	public String cpf;
	public int cod_endereco;
	
	public ClienteDTO() {}
	
	public ClienteDTO(int cod_cliente, String nome_cliente, String cpf, int cod_endereco) {
		this.cod_cliente = cod_cliente;
		this.nome_cliente = nome_cliente;
		this.cpf = cpf;
		this.cod_endereco = cod_endereco;
	}
	
	public ClienteDTO(Cliente c) {
		this.cod_cliente = c.getCod_cliente();
		this.nome_cliente = c.getNome_cliente();
		this.cpf = c.getCpf();
		this.cod_endereco = c.getCod_endereco();
	}
	
	
}
