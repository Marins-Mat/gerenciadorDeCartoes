package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DTO.ContaDTO;
import model.Conta;



public class ContaDAO extends DAO{
	
	
	public ArrayList<ContaDTO> listarContas(String cpf) {

		String sql = "Select nome_cliente, cli.cod_cliente, nome_estabelecimento, est.cod_estabelecimento, con.cod_conta, con.status, con.limite_total, con.consumo_total from cliente cli inner join conta con on cli.cpf = ? and cli.cod_cliente = con.cod_cliente inner join estabelecimento est on con.cod_estabelecimento = est.cod_estabelecimento";
		ArrayList<ContaDTO> dtos = new ArrayList<ContaDTO>();
		
		try {
			Connection con = getConnection();
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, cpf);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				
				Conta c = new Conta(rs.getInt("cod_conta"), rs.getInt("cod_cliente"), rs.getString("nome_cliente"), rs.getString("nome_estabelecimento"), rs.getInt("cod_estabelecimento"), rs.getDouble("limite_total"), rs.getDouble("consumo_total"), rs.getString("status"));
				dtos.add(new ContaDTO(c));
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtos;
	}
	
	public boolean alterarLimite(double limite_desejado, int cod_conta) {
		String sql = "Update conta c set limite_total = ? where cod_conta=?";
		
		
		try {
			Connection conn = getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql);
			
			stmt.setDouble(1, limite_desejado);
			stmt.setInt(2, cod_conta);
			
			stmt.executeUpdate();
	        
	
	        return true;
	        
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}
}
