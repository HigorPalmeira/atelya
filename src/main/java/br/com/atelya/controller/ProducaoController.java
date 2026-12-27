package br.com.atelya.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.ProducaoDAO;
import br.com.atelya.model.Peca;
import br.com.atelya.model.Producao;
import br.com.atelya.model.Usuario;
import br.com.atelya.model.enums.StatusProducao;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class ProducaoController
 */
@WebServlet(name = "/ProducaoController", urlPatterns = { "/ProducaoController", "/InserirProducao", "/ListarProducao",
		"/AtualizarProducao", "/DeletarProducao" })
public class ProducaoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ProducaoDAO producaoDao;

	@Override
	public void init() throws ServletException {

		try {

			producaoDao = new ProducaoDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar ProducaoDAO", e);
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
				case "/ProducaoController":
				case "/ListarProducao":
					listarProducao(request, response);
					break;

				default:
					listarProducao(request, response);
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
			
			switch (path) {
				case "/InserirProducao":
					addProducao(request, response);
					break;

				case "/AtualizarProducao":
					atualizarProducao(request, response);
					break;

				case "/DeletarProducao":
					excluirProducao(request, response);
					break;
			
				default:
					listarProducao(request, response);
					break;
			}

		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	private void addProducao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		String paramIdPeca = request.getParameter("idPeca");
		String paramIdUsuario = request.getParameter("idUsuario");
		
		Integer tempoGasto = Integer.parseInt(request.getParameter("tempoGasto"));
		BigDecimal pesoFinal = new BigDecimal(request.getParameter("pesoFinal"));
		Date data = Date.valueOf(request.getParameter("data"));
		StatusProducao status = StatusProducao.valueOf(request.getParameter("statusProducao"));
		String tamanho = request.getParameter("tamanho");

		Producao producao = new Producao(null, tempoGasto, pesoFinal, data, status, tamanho);

		if (paramIdPeca != null && !paramIdPeca.isBlank()) {
			Integer idPeca = Integer.parseInt(paramIdPeca);
			Peca peca = new Peca();
			peca.setId(idPeca);

			producao.setPeca(peca);
		}

		if (paramIdUsuario != null && !paramIdUsuario.isBlank()) {
			Integer idUsuario = Integer.parseInt(paramIdUsuario);
			Usuario usuario = new Usuario();
			usuario.setId(idUsuario);

			producao.setUsuario(usuario);
		}

		producaoDao.addProducao(producao);

		response.sendRedirect("index.jsp");

	}

	private void listarProducao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		List<Producao> listaProducoes = producaoDao.listarProducoes();
		request.setAttribute("listaProducoes", listaProducoes);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaProducao.jsp");
		dispatcher.forward(request, response);

	}

	private void atualizarProducao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer idProducao = Integer.parseInt(request.getParameter("idProducao"));

		String paramIdPeca = request.getParameter("idPeca");
		String paramIdUsuario = request.getParameter("idUsuario");
		
		Integer tempoGasto = Integer.parseInt(request.getParameter("tempoGasto"));
		BigDecimal pesoFinal = new BigDecimal(request.getParameter("pesoFinal"));
		Date data = Date.valueOf(request.getParameter("data"));
		StatusProducao status = StatusProducao.valueOf(request.getParameter("statusProducao"));
		String tamanho = request.getParameter("tamanho");

		Producao producao = new Producao(idProducao, null, null, tempoGasto, pesoFinal, data, status, tamanho);

		if (paramIdPeca != null && !paramIdPeca.isBlank()) {
			Integer idPeca = Integer.parseInt(paramIdPeca);
			Peca peca = new Peca();
			peca.setId(idPeca);

			producao.setPeca(peca);
		}

		if (paramIdUsuario != null && !paramIdUsuario.isBlank()) {
			Integer idUsuario = Integer.parseInt(paramIdUsuario);
			Usuario usuario = new Usuario();
			usuario.setId(idUsuario);

			producao.setUsuario(usuario);
		}

		producaoDao.atualizarProducao(producao);

		response.sendRedirect("index.jsp");

	}

	private void excluirProducao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("idProducao"));

		producaoDao.excluirProducao(id);

		response.sendRedirect("index.jsp");

	}

}
