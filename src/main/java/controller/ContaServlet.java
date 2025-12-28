package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import DAO.ContaCompletaDao;
import DAO.ContaDAO;
import DTO.ContaCompletaDto;

@WebServlet(urlPatterns = {"/ExibeConta", "/atualizarLimite"})
public class ContaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public ContaServlet() {}


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	class identificadorConta {
		int cod_cliente;
		int cod_estabelecimento;
		double limite_desejado;
		int cod_conta;
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		BufferedReader reader = request.getReader();
		Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
		identificadorConta iden = gson.fromJson(reader, identificadorConta.class);
		
		
		int cod_cliente = iden.cod_cliente;
		int cod_estabelecimento = iden.cod_estabelecimento;
		
		
		ContaCompletaDao dao = new ContaCompletaDao();
		ContaCompletaDto contaCompleta = dao.getDados(cod_cliente, cod_estabelecimento);
		
		String json = gson.toJson(contaCompleta);

		PrintWriter writer = response.getWriter();
		writer.print(json);
		writer.flush();
		writer.close();
		
	}

	
	
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BufferedReader reader = req.getReader();
		Gson gson = new Gson();
		
		identificadorConta iden = gson.fromJson(reader, identificadorConta.class);
		
		ContaDAO dao = new ContaDAO();
		boolean sucesso = dao.alterarLimite(iden.limite_desejado, iden.cod_conta);
		
		
		PrintWriter writer = resp.getWriter();
		if (sucesso) {
			writer.print("{\"status\":\"sucesso\",\"mensagem\":\"Limite alterado com sucesso!\"}");
		}else {
			writer.print("{\"status\":\"erro\",\"mensagem\":\"Erro na alteração de limite!\"}");
		}
		writer.flush();
		
		
	}
	
	

}
