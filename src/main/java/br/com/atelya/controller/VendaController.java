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

import br.com.atelya.dao.VendaDAO;
import br.com.atelya.model.Cliente;
import br.com.atelya.model.Usuario;
import br.com.atelya.model.Venda;
import br.com.atelya.model.enums.StatusVenda;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class VendaController
 */
@WebServlet(name = "/VendaController", urlPatterns = { "/VendaController", "/InserirVenda", "/ListarVenda",
		"/AtualizarVenda", "/DeletarVenda" })
public class VendaController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private VendaDAO vendaDao;

	@Override
	public void init() throws ServletException {

		try {

			vendaDao = new VendaDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar VendaDAO", e);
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
				case "/VendaController":
					listarVenda(request, response);
					break;

				case "/ListarVenda":
					listarVenda(request, response);
					break;

				default:
					listarVenda(request, response);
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
				case "/InserirVenda":
					addVenda(request, response);
					break;

				case "/AtualizarVenda":
					atualizarVenda(request, response);
					break;

				case "/DeletarVenda":
					excluirVenda(request, response);
					break;

				default:
					listarVenda(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	private void addVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		String paramIdCliente = request.getParameter("idCliente");
		String paramIdUsuario = request.getParameter("idUsuario");

		Date data = Date.valueOf(request.getParameter("data"));
		BigDecimal valor = new BigDecimal(request.getParameter("valor"));
		StatusVenda status = StatusVenda.valueOf(request.getParameter("status"));

		Venda venda = new Venda(null, null, data, valor, status);

		if (paramIdCliente != null && !paramIdCliente.isBlank()) {
			Integer idCliente = Integer.parseInt(paramIdCliente);
			Cliente cliente = new Cliente();
			cliente.setId(idCliente);

			venda.setCliente(cliente);
		}

		if (paramIdUsuario != null && !paramIdUsuario.isBlank()) {
			Integer idUsuario = Integer.parseInt(paramIdUsuario);
			Usuario usuario = new Usuario();
			usuario.setId(idUsuario);

			venda.setUsuario(usuario);
		}

		vendaDao.addVenda(venda);

		response.sendRedirect("index.jsp");

	}

	private void listarVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		List<Venda> listaVendas = vendaDao.listarVendas();
		request.setAttribute("listaVendas", listaVendas);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaVenda.jsp");
		dispatcher.forward(request, response);

	}

	private void atualizarVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer idVenda = Integer.parseInt(request.getParameter("idVenda"));

		String paramIdCliente = request.getParameter("idCliente");
		String paramIdUsuario = request.getParameter("idUsuario");

		Date data = Date.valueOf(request.getParameter("data"));
		BigDecimal valor = new BigDecimal(request.getParameter("valor"));
		StatusVenda status = StatusVenda.valueOf(request.getParameter("status"));

		Venda venda = new Venda(idVenda, null, null, data, valor, status);

		if (paramIdCliente != null && !paramIdCliente.isBlank()) {
			Integer idCliente = Integer.parseInt(paramIdCliente);
			Cliente cliente = new Cliente();
			cliente.setId(idCliente);

			venda.setCliente(cliente);
		}

		if (paramIdUsuario != null && !paramIdUsuario.isBlank()) {
			Integer idUsuario = Integer.parseInt(paramIdUsuario);
			Usuario usuario = new Usuario();
			usuario.setId(idUsuario);

			venda.setUsuario(usuario);
		}

		vendaDao.atualizarVenda(venda);

		response.sendRedirect("index.jsp");

	}

	private void excluirVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("id"));

		vendaDao.excluirVenda(id);

		response.sendRedirect("index.jsp");

	}

}
