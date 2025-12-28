package DTO;

import java.sql.Date;

public class ContaCompletaDto {

	// Cliente
	public String nome_cliente;
	public String cpf;

	// Endereco
	public String logradouro;
	public String bairro;
	public String municipio;
	public String uf;
	public String cep;

	//Estabelecimento
	public String nome_estabelecimento;
	
	
	//Conta 
	public double limite_total;
	public double consumo_total;
	public double limite_disponivel;
	public String status_conta;
	
	// Cartao
	public String numero_cartao;
	public String status_cartao;
	public Date vencimento_cartao;

	//Fatura
	public double valor_fatura;
	public Date vencimento_fatura;
	public Date fechamento_fatura;
	
	
	
	

}
