package br.com.atelya.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.CompraDAO;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class CompraController
 */
@WebServlet(name = "/CompraController", urlPatterns = { "/CompraController", "/InserirCompra", "/ListarCompra",
		"/AtualizarCompra", "/DeletarCompra" })
public class CompraController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private CompraDAO compraDao;

	@Override
	public void init() throws ServletException {

		try {
			
			compraDao = new CompraDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar CompraDAO", e);
		}

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
