package DTO;

import model.Endereco;

public class EnderecoDto {

	public int cod_endereco;
	public String logradouro;
	public String bairro;
	public String municipio;
	public String uf;
	
	public EnderecoDto() {}

	public EnderecoDto(int cod_endereco, String logradouro, String bairro, String municipio, String uf) {
		super();
		this.cod_endereco = cod_endereco;
		this.logradouro = logradouro;
		this.bairro = bairro;
		this.municipio = municipio;
		this.uf = uf;
	}

	public EnderecoDto(Endereco e) {
		super();
		this.cod_endereco = e.getCod_endereco();
		this.logradouro = e.getLogradouro();
		this.bairro = e.getBairro();
		this.municipio = e.getMunicipio();
		this.uf = e.getUf();
	}
	
	
	
	
}
