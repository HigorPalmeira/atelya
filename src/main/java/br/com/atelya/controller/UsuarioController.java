package br.com.atelya.controller;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.atelya.dao.UsuarioDAO;
import br.com.atelya.model.Usuario;
import br.com.atelya.utils.ConnectionDB;
import br.com.atelya.utils.Criptografia;

/**
 * Servlet implementation class UsuarioController
 */
@WebServlet(name = "/UsuarioController", urlPatterns = { "/UsuarioController", "/InserirUsuario", "/ListarUsuario",
		"/AtualizarUsuario", "/DeletarUsuario" })
public class UsuarioController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private UsuarioDAO usuarioDao;

	@Override
	public void init() throws ServletException {

		try {

			usuarioDao = new UsuarioDAO(ConnectionDB.getConnection());

		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar UsuarioDAO", e);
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
				case "/UsuarioController":
					listarUsuario(request, response);
					break;

				case "/ListarUsuario":
					listarUsuario(request, response);
					break;

				default:
					listarUsuario(request, response);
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
				case "/InserirUsuario":
					addUsuario(request, response);
					break;

				case "/AtualizarUsuario":
					atualizarUsuario(request, response);
					break;

				case "/DeletarUsuario":
					excluirUsuario(request, response);
					break;

				default:
					listarUsuario(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}

	}

	private void addUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, NoSuchAlgorithmException, SQLException {

		String nome = request.getParameter("nome");
		String email = request.getParameter("email");
		String papel = request.getParameter("papel");
		
		String senha1 = Criptografia.criptografar(request.getParameter("senha1"));
		String senha2 = Criptografia.criptografar(request.getParameter("senha2"));

		if (!senha1.equals(senha2)) {
			throw new RuntimeException("As senhas não correspondem entre si!");
		}

		Usuario usuario = new Usuario(nome, email, senha1, papel);

		usuarioDao.addUsuario(usuario);

		response.sendRedirect("index.jsp");

	}

	private void listarUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		List<Usuario> listaUsuarios = usuarioDao.listarUsuarios();
		request.setAttribute("listaUsuarios", listaUsuarios);
		RequestDispatcher dispatcher = request.getRequestDispatcher("listaUsuario.jsp");
		dispatcher.forward(request, response);

	}

	private void atualizarUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, NoSuchAlgorithmException, SQLException {

		Integer id = Integer.parseInt(request.getParameter("id"));
		String nome = request.getParameter("nome");
		String email = request.getParameter("email");
		String papel = request.getParameter("papel");

		String senha1 = Criptografia.criptografar(request.getParameter("senha1"));
		String senha2 = Criptografia.criptografar(request.getParameter("senha2"));

		if(!senha1.equals(senha2)) {
			throw new RuntimeException("As senhas não correspondem entre si!");
		}

		Usuario usuario = new Usuario(id, nome, email, senha1, papel);

		usuarioDao.atualizarUsuario(usuario);

		response.sendRedirect("index.jsp");

	}

	private void excluirUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {

		Integer id = Integer.parseInt("id");

		usuarioDao.excluirUsuario(id);

		response.sendRedirect("index.jsp");

	}

}
