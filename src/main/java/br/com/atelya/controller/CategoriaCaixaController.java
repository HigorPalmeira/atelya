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

import br.com.atelya.dao.CategoriaCaixaDAO;
import br.com.atelya.model.CategoriaCaixa;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class CategoriaCaixaController
 */
@WebServlet(
		name="/CategoriaCaixaController",
		urlPatterns= {
				"/CategoriaCaixaController",
				"/InserirCategoriaCaixa",
				"/ListarCategoriaCaixa",
				"/AtualizarCategoriaCaixa",
				"/DeletarCategoriaCaixa"
		})
public class CategoriaCaixaController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private CategoriaCaixaDAO categoriaCaixaDao;

	@Override
	public void init() throws ServletException {

		try {

			categoriaCaixaDao = new CategoriaCaixaDAO(ConnectionDB.getConnection());
			
		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar CategoriaCaixaDAO", e);
		}

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/CategoriaCaixaController":
				case "/ListarCategoriaCaixa":
					listarCategoriaCaixa(request, response);
					break;
					
				default:
					listarCategoriaCaixa(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/ListarCategoriaCaixa":
					listarCategoriaCaixa(request, response);
					break;
					
				case "/InserirCategoriaCaixa":
					addCategoriaCaixa(request, response);
					break;
					
				case "/AtualizarCategoriaCaixa":
					atualizarCategoriaCaixa(request, response);
					break;
					
				case "/DeletarCategoriaCaixa":
					excluirCategoriaCaixa(request, response);
					break;
				
				default:
					listarCategoriaCaixa(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
	
	}

	private void addCategoriaCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
	
		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");
		
		CategoriaCaixa categoriaCaixa = new CategoriaCaixa(nome, descricao);
		
		categoriaCaixaDao.addCategoriaCaixa(categoriaCaixa);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void listarCategoriaCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
	
		List<CategoriaCaixa> categoriasCaixa = categoriaCaixaDao.listarCategoriasCaixa();
		request.setAttribute("listaCategoriasCaixa", categoriasCaixa);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaCategoriaCaixa.jsp");
		dispatcher.forward(request, response);
		
	}
	
	private void atualizarCategoriaCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		String nomeNovo = request.getParameter("nome");
		String descricaoNova = request.getParameter("descricao");
		
		CategoriaCaixa categoriaCaixa = new CategoriaCaixa(id, nomeNovo, descricaoNova);
		
		categoriaCaixaDao.atualizarCategoriaCaixa(categoriaCaixa);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void excluirCategoriaCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		categoriaCaixaDao.excluirCategoriaCaixa(id);
		
		response.sendRedirect("index.jsp");
		
	}
		
}
