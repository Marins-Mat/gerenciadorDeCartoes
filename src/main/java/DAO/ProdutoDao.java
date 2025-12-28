package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DTO.ProdutoDto;

public class ProdutoDao extends DAO {

	public ArrayList<ProdutoDto> getProdutos(int cod_conta) {
		
		String sql = """
		        SELECT 
	            p.cod_produto,
	            p.nome_produto,
	            p.valor_produto,
	            CASE 
	                WHEN cp.cod_conta IS NULL THEN false
	                ELSE true
	            END AS ativo
	        FROM produto p
	        LEFT JOIN conta_produto cp 
	               ON p.cod_produto = cp.cod_produto
	              AND cp.cod_conta = ?
	        ORDER BY p.cod_produto;
	    """;
		ArrayList<ProdutoDto> dtos = new ArrayList<ProdutoDto>();
		
		try {
			Connection conn = getConnection();

			PreparedStatement stmt = conn.prepareStatement(sql);
			
			stmt.setInt(1, cod_conta);
			
			ResultSet rs = stmt.executeQuery();
			
			
			
			while (rs.next()) {
				dtos.add(new ProdutoDto(rs.getInt("cod_produto"), rs.getString("nome_produto"), rs.getDouble("valor_produto"), rs.getBoolean("ativo")));
				
			}
			return dtos;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
