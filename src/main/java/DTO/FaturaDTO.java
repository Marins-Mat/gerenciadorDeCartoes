package DTO;

import java.sql.Date;

import model.Fatura;

public class FaturaDTO {

	public int cod_fatura;
	public int cod_barras;
	public double valor;
	public Date vencimento_fatura;
	public Date fechamento_fatura;
	public int cod_conta;
	
	public FaturaDTO() {}
	
	public FaturaDTO(int cod_fatura, int cod_barras, double valor, Date vencimento_fatura, Date fechamento_fatura, int cod_conta) {
		super();
		this.cod_fatura = cod_fatura;
		this.cod_barras = cod_barras;
		this.valor = valor;
		this.vencimento_fatura = vencimento_fatura;
		this.fechamento_fatura = fechamento_fatura;
		this.cod_conta = cod_conta;
	}
	public FaturaDTO(Fatura f) {
		super();
		this.cod_fatura = f.getCod_fatura();
		this.cod_barras = f.getCod_barras();
		this.valor = f.getValor();
		this.vencimento_fatura = f.getVencimento_fatura();
		this.fechamento_fatura = f.getFechamento_fatura();
		this.cod_conta = f.getCod_conta();
	}
	
	
	
	
	
}
