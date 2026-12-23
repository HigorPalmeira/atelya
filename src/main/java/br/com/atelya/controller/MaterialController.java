package br.com.atelya.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.MaterialDAO;
import br.com.atelya.model.Cor;
import br.com.atelya.model.Material;
import br.com.atelya.model.TipoMaterial;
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

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/MaterialController":
				case "/ListarMaterial":
					listarMaterial(request, response);
					break;
					
				default:
					listarMaterial(request, response);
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
				case	 "/InserirMaterial":
					addMaterial(request, response);
					break;
					
				case "/AtualizarMaterial":
					atualizarMaterial(request, response);
					break;
					
				case "/DeletarMaterial":
					excluirMaterial(request, response);
					break;
					
				default:
					listarMaterial(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}
	
	private void addMaterial(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
		
		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");
		Integer quantidade = Integer.parseInt(request.getParameter("quantidade"));
		String unidadeMedida = request.getParameter("unidadeMedida");
		BigDecimal valor = new BigDecimal(request.getParameter("valor"));
		
		String paramIdCor = request.getParameter("idCor");
		String paramIdTipoMaterial = request.getParameter("idTipoMaterial");
		
		Material material = new Material(null, null, nome, descricao, quantidade, unidadeMedida, valor);
		
		if (paramIdCor != null & !paramIdCor.isBlank()) {
			Integer idCor = Integer.parseInt(paramIdCor);
			
			Cor cor = new Cor();
			cor.setId(idCor);
			
			material.setCor(cor);
		}
		
		if (paramIdTipoMaterial != null && !paramIdTipoMaterial.isBlank()) {
			Integer idTipoMaterial = Integer.parseInt(paramIdTipoMaterial);
			
			TipoMaterial tipoMaterial = new TipoMaterial();
			tipoMaterial.setId(idTipoMaterial);
			
			material.setTipoMaterial(tipoMaterial);
		}
		
		materialDao.addMaterial(material);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void listarMaterial(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException, ServletException {
		
		List<Material> listaMateriais = materialDao.listarMateriais();
		request.setAttribute("listaMateriais", listaMateriais);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaMateriais.jsp");
		dispatcher.forward(request, response);
		
	}
	
	private void atualizarMaterial(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
		
		Integer idMaterial = Integer.parseInt(request.getParameter("idMaterial"));
		String nome = request.getParameter("nome");
		String descricao = request.getParameter("descricao");
		Integer quantidade = Integer.parseInt(request.getParameter("quantidade"));
		String unidadeMedida = request.getParameter("unidadeMedida");
		BigDecimal valor = new BigDecimal(request.getParameter("valor"));
		
		String paramIdCor = request.getParameter("idCor");
		String paramIdTipoMaterial = request.getParameter("idTipoMaterial");
		
		Material material = new Material(idMaterial, null, null, nome, descricao, quantidade, unidadeMedida, valor);
		
		if (paramIdCor != null & !paramIdCor.isBlank()) {
			Integer idCor = Integer.parseInt(paramIdCor);
			
			Cor cor = new Cor();
			cor.setId(idCor);
			
			material.setCor(cor);
		}
		
		if (paramIdTipoMaterial != null && !paramIdTipoMaterial.isBlank()) {
			Integer idTipoMaterial = Integer.parseInt(paramIdTipoMaterial);
			
			TipoMaterial tipoMaterial = new TipoMaterial();
			tipoMaterial.setId(idTipoMaterial);
			
			material.setTipoMaterial(tipoMaterial);
		}
		
		materialDao.atualizarMaterial(material);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void excluirMaterial(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("idMaterial"));
		
		materialDao.excluirMaterial(id);
		
		response.sendRedirect("index.jsp");
		
	}

}
