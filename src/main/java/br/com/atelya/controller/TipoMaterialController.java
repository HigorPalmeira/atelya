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

import br.com.atelya.dao.TipoMaterialDAO;
import br.com.atelya.model.TipoMaterial;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class TipoMaterialController
 */
@WebServlet(name = "/TipoMaterialController", urlPatterns = { "/TipoMaterialController", "/InserirTipoMaterial",
		"/ListarTipoMaterial", "/AtualizarTipoMaterial", "/DeletarTipoMaterial" })
public class TipoMaterialController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private TipoMaterialDAO tipoMaterialDao;

	@Override
	public void init() throws ServletException {

		try {

			tipoMaterialDao = new TipoMaterialDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar TipoMaterialDAO", e);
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
				case "/TipoMaterialController":
					listarTipoMaterial(request, response);
					break;

				case "/ListarTipoMaterial":
					listarTipoMaterial(request, response);
					break;

				default:
					listarTipoMaterial(request, response);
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
				case "/InserirTipoMaterial":
					addTipoMaterial(request, response);
					break;

				case "/AtualizarTipoMaterial":
					atualizarTipoMaterial(request, response);
					break;

				case "/DeletarTipoMaterial":
					excluirTipoMaterial(request, response);
					break;

				default:
					listarTipoMaterial(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	private void addTipoMaterial(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");

		TipoMaterial tipoMaterial = new TipoMaterial(nome, descricao);

		tipoMaterialDao.addTipoMaterial(tipoMaterial);

		response.sendRedirect("index.jsp");

	}

	private void listarTipoMaterial(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		List<TipoMaterial> listaTiposMaterial = tipoMaterialDao.listarTiposMaterial();
		request.setAttribute("listaTiposMaterial", listaTiposMaterial);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaTipoMaterial.jsp");
		dispatcher.forward(request, response);

	}

	private void atualizarTipoMaterial(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("id"));
		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");

		TipoMaterial tipoMaterial = new TipoMaterial(id, nome, descricao);

		tipoMaterialDao.atualizarTipoMaterial(tipoMaterial);

		response.sendRedirect("index.jsp");

	}

	private void excluirTipoMaterial(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("id"));

		tipoMaterialDao.excluirTipoMaterial(id);

		response.sendRedirect("index.jsp");

	}

}
