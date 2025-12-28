	package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ContaProdutoDao extends DAO {

	public boolean add(int cod_conta, int cod_produto) {
		String sql = "Call proc_insertcontaproduto(?, ?);";

		try {
			Connection conn = getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, cod_conta);
			stmt.setInt(2, cod_produto);

			stmt.execute();

			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean delete(int cod_conta, int cod_produto) {
		String sql = "Call proc_deletecontaproduto(?, ?);";

		try {
			Connection conn = getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, cod_conta);
			stmt.setInt(2, cod_produto);

			stmt.execute();

			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
