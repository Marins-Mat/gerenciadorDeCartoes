package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.google.gson.Gson;

import DAO.ContaProdutoDao;
import DAO.ProdutoDao;
import DTO.ProdutoDto;

@WebServlet("/produtos")
public class ProdutosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ProdutosServlet() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	class identificadorProduto {
		String action;
		int cod_conta;
		int cod_produto;
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		BufferedReader reader = request.getReader();
		Gson gson = new Gson();
		identificadorProduto iden = gson.fromJson(reader, identificadorProduto.class);
		

		switch (iden.action) {
		case "listar": {
			ProdutoDao dao = new ProdutoDao();
			ArrayList<ProdutoDto> produtos = dao.getProdutos(iden.cod_conta);
			enviarJson(response, gson.toJson(produtos));
			break;
		}
		case "adicionar": {
			ContaProdutoDao dao = new ContaProdutoDao();
			boolean sucesso =dao.add(iden.cod_conta, iden.cod_produto);
			
			if(sucesso) {
				enviarJson(response, "{\"status\":\"sucesso\",\"mensagem\":\"Produto adicionado com sucesso\"}");
			}else {
				enviarJson(response, "{\"status\":\"sucesso\",\"mensagem\":\"Produto não adicionado\"}");
			}
			break;
			}
		}
	}

	private void enviarJson(HttpServletResponse response, String json) throws IOException {
		PrintWriter writer = response.getWriter();
		writer.print(json);
		writer.flush();
	}

	protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BufferedReader reader = req.getReader();
		Gson gson = new Gson();
		identificadorProduto iden = gson.fromJson(reader, identificadorProduto.class);
		
		ContaProdutoDao dao = new ContaProdutoDao();
		 try {

		        boolean sucesso = dao.delete(iden.cod_conta, iden.cod_produto);

		        
		        if (sucesso) {
		            resp.getWriter().write("{\"status\":\"sucesso\",\"mensagem\":\"Produto removido com sucesso\"}");
		        } else {
		            resp.getWriter().write("{\"status\":\"erro\",\"mensagem\":\"Produto não encontrado ou não pode ser removido\"}");
		        }
		    } catch (Exception e) {
		        resp.getWriter().write("{\"status\":\"erro\",\"mensagem\":\"Erro ao tentar remover o produto\"}");
		        e.printStackTrace();
		    }

	}

}
