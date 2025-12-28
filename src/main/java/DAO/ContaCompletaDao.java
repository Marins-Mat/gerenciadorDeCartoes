package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DTO.ContaCompletaDto;

public class ContaCompletaDao extends DAO{

	
	
	public ContaCompletaDto getDados(int cod_cliente, int cod_estabelecimento) {	
		String sql = "Select *, func_calcular_saldo_disponivel(vw.cod_conta) as limite_disponivel from vw_conta_completa vw where cod_cliente = ? and cod_estabelecimento = ?";
		
		
		
		try {
			ContaCompletaDto dto = null;
			
			
			Connection con = getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setInt(1, cod_cliente);
			stmt.setInt(2, cod_estabelecimento);
			
			ResultSet rs = stmt.executeQuery();
			
			
			if (rs.next()) {
				dto = new ContaCompletaDto();
				
				dto.nome_cliente = rs.getString("nome_cliente");
				dto.cpf = rs.getString("cpf");

				dto.logradouro= rs.getString("logradouro");
				dto.bairro= rs.getString("bairro");
				dto.municipio= rs.getString("municipio");
				dto.uf= rs.getString("uf");
				dto.cep= rs.getString("cep");
				
				dto.nome_estabelecimento = rs.getString("nome_estabelecimento");
				
				dto.status_conta = rs.getString("status_conta");
				dto.limite_total = rs.getDouble("limite_total");
				dto.consumo_total = rs.getDouble("consumo_total");
				

				dto.limite_disponivel = rs.getDouble("limite_disponivel");
				
				

				dto.numero_cartao = rs.getString("numero_cartao");
				dto.status_cartao = rs.getString("status_cartao");
				dto.vencimento_cartao = rs.getDate("vencimento_cartao");
				
				dto.valor_fatura = rs.getDouble("valor_fatura");
				dto.vencimento_fatura = rs.getDate("vencimento_fatura");
				dto.fechamento_fatura = rs.getDate("fechamento_fatura");
				
				
			}

			return dto;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
}
