package br.com.atelya.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.MaterialDAO;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class MaterialController
 */
@WebServlet(name = "/MaterialController", urlPatterns = { "/MaterialController", "/InserirMaterial", "/ListarMaterial",
		"/AtualizarMaterial", "/DeletarMaterial" })
public class MaterialController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private MaterialDAO materialDao;

	@Override
	public void init() throws ServletException {

		try {

			materialDao = new MaterialDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar MaterialDAO", e);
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
