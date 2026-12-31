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

import br.com.atelya.dao.CaixaDAO;
import br.com.atelya.model.Caixa;
import br.com.atelya.model.CategoriaCaixa;
import br.com.atelya.model.Compra;
import br.com.atelya.model.Venda;
import br.com.atelya.model.enums.StatusCaixa;
import br.com.atelya.model.enums.TipoCaixa;
import br.com.atelya.utils.ConnectionDB;

/**
 * Servlet implementation class CaixaDAO
 */
@WebServlet(
		name="/CaixaController",
		urlPatterns= {
				"/CaixaController",
				"/InserirCaixa",
				"/ListarCaixa",
				"/AtualizarCaixa",
				"/DeletarCaixa"
		})
public class CaixaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private CaixaDAO caixaDao;
       
    @Override
    public void init() throws ServletException {
	    	
    		try {
			
    			caixaDao = new CaixaDAO(ConnectionDB.getConnection());
    			
		} catch (Exception e) {
			throw new ServletException("Erro ao inicializar CaixaDAO", e);
		}
    	
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String path = request.getServletPath();
		
		try {
			
			switch(path) {
				case "/CaixaController":
				case "/ListarCaixa":
					listarCaixa(request, response);
					break;
					
				default:
					listarCaixa(request, response);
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
				case "/ListarCaixa":
					listarCaixa(request, response);
					break;
					
				case "/InserirCaixa":
					addCaixa(request, response);
					break;
					
				case "/AtualizarCaixa":
					atualizarCaixa(request, response);
					break;
					
				case "/DeletarCaixa":
					excluirCaixa(request, response);
					break;
					
				default:
					listarCaixa(request, response);
					break;
			}
			
		} catch (Exception e) {
			throw new ServletException(e);
		}
		
	}
	
	private void addCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer idCategoriaCaixa = Integer.parseInt( request.getParameter("idCategoriaCaixa") );
		
		TipoCaixa tipoCaixa = TipoCaixa.valueOf( request.getParameter("tipoCaixa") );
		
		BigDecimal valor = new BigDecimal( request.getParameter("valor") );
		
		Date data = Date.valueOf( request.getParameter("data") );
		
		CategoriaCaixa categoriaCaixa = new CategoriaCaixa();
		categoriaCaixa.setId(idCategoriaCaixa);
		
		Caixa caixa = new Caixa(categoriaCaixa, tipoCaixa, null, valor, data);
		
		caixaDao.addCaixa(caixa);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void listarCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		List<Caixa> caixas = caixaDao.listarCaixas();
		request.setAttribute("listaCaixas", caixas);
		RequestDispatcher dispatcher = request.getRequestDispatcher("pages/caixas.jsp");
		dispatcher.forward(request, response);
		
	}
	
	private void atualizarCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer idCaixa = Integer.parseInt( request.getParameter("idCaixa") );
		Integer idCategoriaCaixa = Integer.parseInt(request.getParameter("idCategoriaCaixa"));
		Integer idVenda = Integer.parseInt(request.getParameter("idVenda"));
		Integer idCompra = Integer.parseInt(request.getParameter("idCompra"));
		
		TipoCaixa tipoCaixa = TipoCaixa.valueOf( request.getParameter("tipoCaixa") );
		StatusCaixa statusCaixa = StatusCaixa.valueOf( request.getParameter("statusCaixa") );
		
		BigDecimal valor = new BigDecimal( request.getParameter("valor") );
		
		Date data = Date.valueOf(request.getParameter("data"));
		
		CategoriaCaixa categoriaCaixa = new CategoriaCaixa();
		categoriaCaixa.setId(idCategoriaCaixa);
		
		Venda venda = new Venda();
		venda.setId(idVenda);
		
		Compra compra = new Compra();
		compra.setId(idCompra);
		
		Caixa caixa = new Caixa(idCaixa, categoriaCaixa, compra, venda, tipoCaixa, statusCaixa, valor, data);
		
		caixaDao.atualizarCaixa(caixa);
		
		response.sendRedirect("index.jsp");
		
	}
	
	private void excluirCaixa(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		
		Integer id = Integer.parseInt(request.getParameter("idCaixa"));
		
		caixaDao.excluirCaixa(id);
		
		response.sendRedirect("index.jsp");
		
	}

}
