package model;

public class Conta {
	private int cod_conta;
	private String nome_cliente;
	private double limite_total;
	private double consumo_total;
	private int cod_cliente;
	private String nome_estabelecimento;
	private int cod_estabelecimento;
	private String status_conta;
	

	public Conta(int cod_conta, int cod_cliente, String nome_cliente, String nome_estabelecimento, int cod_estabelecimento, double limite_total, double consumo_total, String status_conta) {
		this.cod_conta = cod_conta;
		this.status_conta = status_conta;
		this.cod_cliente = cod_cliente;
		this.nome_cliente = nome_cliente;
		this.cod_estabelecimento=cod_estabelecimento;
		this.nome_estabelecimento = nome_estabelecimento;
		this.limite_total = limite_total;
		this.consumo_total = consumo_total;
	}
	
	public Conta() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return cod_conta;
	}
	public void setId(int id) {
		this.cod_conta = id;
	}
	public String getStatus() {
		return status_conta;
	}
	public void setStatus(String status) {
		this.status_conta = status;
	}
	public String getNome_cliente() {
		return nome_cliente;
	}
	public void setNome_cliente(String nome_cliente) {
		this.nome_cliente = nome_cliente;
	}
	public String getNome_estabelecimento() {
		return nome_estabelecimento;
	}
	public void setNome_estabelecimento(String nome_estabelecimento) {
		this.nome_estabelecimento = nome_estabelecimento;
	}
	public int getCod_conta() {
		return cod_conta;
	}

	public void setCod_conta(int cod_conta) {
		this.cod_conta = cod_conta;
	}

	public int getCod_cliente() {
		return cod_cliente;
	}

	public void setCod_cliente(int cod_cliente) {
		this.cod_cliente = cod_cliente;
	}

	public int getCod_estabeleciemento() {
		return cod_estabelecimento;
	}

	public void setCod_estabeleciemento(int cod_estabeleciemento) {
		this.cod_estabelecimento = cod_estabeleciemento;
	}

	
	public double getLimite_total() {
		return limite_total;
	}

	public void setLimite_total(double limite_total) {
		this.limite_total = limite_total;
	}

	public double getConsumo_total() {
		return consumo_total;
	}

	public void setConsumo_total(double consumo_total) {
		this.consumo_total = consumo_total;
	}

	public int getCod_estabelecimento() {
		return cod_estabelecimento;
	}

	public void setCod_estabelecimento(int cod_estabelecimento) {
		this.cod_estabelecimento = cod_estabelecimento;
	}

	public String toString() {
		return "Código da conta: " + cod_conta + " Cod do cliente: " + cod_cliente + " Nome do cliente: " + nome_cliente + " Codigo do estabelecimento: " + cod_estabelecimento + " Nome do estabelecimento: " + nome_estabelecimento + " Status da conta: " + status_conta ;
	}
}
