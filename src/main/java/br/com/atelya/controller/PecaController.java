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

import br.com.atelya.dao.PecaDAO;
import br.com.atelya.model.Peca;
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
		
		String path = request.getServletPath();

		try {
			
			switch(path) {
				case "/PecaController":
				case "/ListarPeca":
					listarPeca(request, response);
					break;

				default:
					listarPeca(request, response);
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		String path = request.getServletPath();

		try {
			
			switch(path) {
				case "/InserirPeca":
					addPeca(request, response);
					break;

				case "/AtualizarPeca":
					atualizarPeca(request, response);
					break;

				case "/DeletarPeca":
					excluirPeca(request, response);
					break;

				default:
					listarPeca(request, response);
					break;
			}

		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	private void addPeca(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");

		Peca peca = new Peca(nome, descricao);

		pecaDao.addPeca(peca);

		response.sendRedirect("index.jsp");

	}

	private void listarPeca(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		List<Peca> listaPecas = pecaDao.listarPecas();
		request.setAttribute("listaPecas", listaPecas);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaPecas.jsp");
		dispatcher.forward(request, response);

	}

	private void atualizarPeca(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("id"));
		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");

		Peca peca = new Peca(id, nome, descricao);

		pecaDao.atualizarPeca(peca);

		response.sendRedirect("index.jsp");

	}

	private void excluirPeca(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("id"));

		pecaDao.excluirPeca(id);

		response.sendRedirect("index.jsp");

	}

}
