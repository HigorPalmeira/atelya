package br.com.atelya.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.CorDAO;
import br.com.atelya.model.Cor;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class CorController
 */
@WebServlet(
		name="CorController",
		urlPatterns= {
				"/CorController"	,
				"/InserirCor",
				"/ListarCores",
				"/AtualizarCor",
				"/DeletarCor"
		}
		)
public class CorController extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	private CorDAO corDao;
	
	public void init() throws ServletException {
		
		try {
			
			corDao = new CorDAO(ConnectionDB.getConnection());
			
		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar CorDAO", e);
		}
		
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/CorController":
				case "/ListarCor":
					listarCor(request, response);
					break;
					
				default:
					listarCor(request, response);
					break;
			}
			
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/ListarCor":
					listarCor(request, response);
					break;
					
				case "/InserirCor":
					addCor(request, response);
					break;
					
				case "/AtualizarCor":
					atualizarCor(request, response);
					break;
					
				case "/DeletarCor":
					excluirCor(request, response);
					break;
					
				default:
					listarCor(request, response);
					break;
			}
			
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}
	
	private void addCor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		
		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");
		
		Cor cor = new Cor(nome, descricao);
		corDao.addCor(cor);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void listarCor(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		
		List<Cor> cores = corDao.listarCores();
		request.setAttribute("listaCores", cores);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaCores.jsp");
		dispatcher.forward(request, response);
		
	}
	
	private void atualizarCor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		String nomeNovo = request.getParameter("nome");
		String descricaoNova = request.getParameter("descricao");
		
		Cor cor = new Cor(id, nomeNovo, descricaoNova);
		
		corDao.atualizarCor(cor);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void excluirCor(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		corDao.excluirCor(id);
		
		response.sendRedirect("index.jsp");
		
	}

}
