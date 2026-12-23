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

import br.com.atelya.dao.CompraDAO;
import br.com.atelya.model.Compra;
import br.com.atelya.model.Usuario;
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
		
		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/CompraController":
				case "/ListarCompra":
					listarCompra(request, response);
					break;
					
				default:
					listarCompra(request, response);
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
				case "/InserirCompra":
					addCompra(request, response);
					break;
					
				case "/AtualizarCompra":
					atualizarCompra(request, response);
					break;
					
				case "/DeletarCompra":
					excluirCompra(request, response);
					break;
					
				default:
					listarCompra(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}
	
	private void addCompra(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Date data = Date.valueOf(request.getParameter("data"));
		BigDecimal valor = new BigDecimal(request.getParameter("valor"));

		Compra compra = new Compra(data, valor);
		
		String paramIdUsuario = request.getParameter("idUsuario");
		if (paramIdUsuario != null && !paramIdUsuario.isBlank()) {
			Integer idUsuario = Integer.parseInt(paramIdUsuario);
			
			Usuario usuario = new Usuario();
			usuario.setId(idUsuario);	
			
			compra.setUsuario(usuario);
		}
		
		compraDao.addCompra(compra);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void listarCompra(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		List<Compra> listaCompras = compraDao.listarCompras();
		request.setAttribute("listaCompras", listaCompras);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaCompras.jsp");
		dispatcher.forward(request, response);
	}
	
	private void atualizarCompra(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer idCompra = Integer.parseInt(request.getParameter("idCompra"));
		Date data = Date.valueOf(request.getParameter("data"));
		BigDecimal valor = new BigDecimal(request.getParameter("valor"));
		
		Compra compra = new Compra(data, valor);
		compra.setId(idCompra);
		
		String paramIdUsuario = request.getParameter("idUsuario");
		if (paramIdUsuario != null && !paramIdUsuario.isBlank()) {
			Integer idUsuario = Integer.parseInt(paramIdUsuario);
			
			Usuario usuario = new Usuario();
			usuario.setId(idUsuario);
			
			compra.setUsuario(usuario);
		}
		
		compraDao.atualizarCompra(compra);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void excluirCompra(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("idCompra"));
		
		compraDao.excluirCompra(id);
		
		response.sendRedirect("index.jsp");
		
	}

}
