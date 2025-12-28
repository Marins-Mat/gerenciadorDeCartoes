package DTO;

import model.Conta;

public class ContaDTO {
	public int cod_conta;
	public String nome_cliente;
	public double limite_total;
	public double consumo_total;
	public String nome_estabelecimento;
	public String status_conta;
	public int cod_cliente;
	public int cod_estabelecimento;
	
	
	public ContaDTO(int cod_conta, String nome_cliente, double limite_total, double consumo_total, String nome_estabelecimento,
			String status_conta, int cod_cliente, int cod_estabelecimento) {

		this.cod_conta = cod_conta;
		this.nome_cliente = nome_cliente;
		this.limite_total = limite_total;
		this.consumo_total = consumo_total;
		this.nome_estabelecimento = nome_estabelecimento;
		this.status_conta = status_conta;
		this.cod_cliente = cod_cliente;
		this.cod_estabelecimento = cod_estabelecimento;
	}
	
	public ContaDTO(Conta co) {
		this.cod_conta = co.getCod_conta();
		this.nome_cliente = co.getNome_cliente();
		this.limite_total = co.getLimite_total();
		this.consumo_total = co.getConsumo_total();
		this.nome_estabelecimento = co.getNome_estabelecimento();
		this.status_conta = co.getStatus();
		this.cod_cliente = co.getCod_cliente();
		this.cod_estabelecimento = co.getCod_estabeleciemento();
	}
	
	public ContaDTO() {}
	
	
}
