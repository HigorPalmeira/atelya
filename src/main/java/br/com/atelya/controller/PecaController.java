package br.com.atelya.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.PecaDAO;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class PecaController
 */
@WebServlet(name = "/PecaController", urlPatterns = { "/PecaController", "/InserirPeca", "/ListarPeca",
		"/AtualizarPeca", "/DeletarPeca" })
public class PecaController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private PecaDAO pecaDao;

	@Override
	public void init() throws ServletException {

		try {

			pecaDao = new PecaDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar PecaDAO", e);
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
