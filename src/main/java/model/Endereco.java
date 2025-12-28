
package model;

public class Endereco {

	private int cod_endereco;
	private String logradouro;
	private String bairro;
	private String municipio;
	private String uf;
	
	public Endereco() {}
	
	public Endereco(int cod_endereco, String logradouro, String bairro, String municipio, String uf) {
		super();
		this.cod_endereco = cod_endereco;
		this.logradouro = logradouro;
		this.bairro = bairro;
		this.municipio = municipio;
		this.uf = uf;
	}
	
	public int getCod_endereco() {
		return cod_endereco;
	}
	public void setCod_endereco(int cod_endereco) {
		this.cod_endereco = cod_endereco;
	}
	public String getLogradouro() {
		return logradouro;
	}
	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
	public String getBairro() {
		return bairro;
	}
	public void setBairro(String bairro) {
		this.bairro = bairro;
	}
	public String getMunicipio() {
		return municipio;
	}
	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}
	public String getUf() {
		return uf;
	}
	public void setUf(String uf) {
		this.uf = uf;
	}
	
	
}
