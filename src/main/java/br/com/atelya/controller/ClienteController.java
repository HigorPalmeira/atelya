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

import br.com.atelya.dao.ClienteDAO;
import br.com.atelya.model.Cliente;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class ClienteController
 */
@WebServlet(
		name="/ClienteController",
		urlPatterns= {
				"/ClienteController",
				"/InserirCliente",
				"/ListarCliente",
				"/AtualizarCliente",
				"/DeletarCliente"
		})
public class ClienteController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private ClienteDAO clienteDao;

	@Override
	public void init() throws ServletException {

		try {
			
			clienteDao = new ClienteDAO(ConnectionDB.getConnection());
			
		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar ClienteDAO", e);
		}
		
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
			
				case "/ClienteController":
				case "/ListarCliente":
					listarCliente(request, response);
					break;
					
				default:
					listarCliente(request, response);
					break;
			
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
			
				case "/InserirCliente":
					addCliente(request, response);
					break;
					
				case "/AtualizarCliente":
					atualizarCliente(request, response);
					break;
					
				case "/DeletarCliente":
					excluirCliente(request, response);
					break;
					
				default:
					listarCliente(request, response);
					break;
			
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}
	
	private void addCliente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		String nome = request.getParameter("nome");
		String telefone = request.getParameter("telefone");
		
		Cliente cliente = new Cliente(nome, telefone);
		
		clienteDao.addCliente(cliente);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void listarCliente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		List<Cliente> listaClientes  = clienteDao.listarClientes();
		
		request.setAttribute("listaClientes", listaClientes);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaClientes.jsp");
		dispatcher.forward(request, response);
		
	}
	
	private void atualizarCliente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		String nome = request.getParameter("nome");
		String telefone = request.getParameter("telefone");
		
		Cliente cliente = new Cliente(id, nome, telefone);
		
		clienteDao.atualizarCliente(cliente);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void excluirCliente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		clienteDao.excluirCliente(id);
		
		response.sendRedirect("index.jsp");
		
	}

}
