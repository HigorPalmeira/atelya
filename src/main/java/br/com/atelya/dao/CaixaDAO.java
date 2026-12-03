package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Caixa;
import br.com.atelya.model.CategoriaCaixa;
import br.com.atelya.model.Cliente;
import br.com.atelya.model.Compra;
import br.com.atelya.model.Usuario;
import br.com.atelya.model.Venda;
import br.com.atelya.model.enums.StatusCaixa;
import br.com.atelya.model.enums.StatusVenda;
import br.com.atelya.model.enums.TipoCaixa;

public class CaixaDAO {
	
	private Connection connection;
	
	public CaixaDAO(Connection connection) {
		
		this.connection = connection;
		
	}
	
	public void addCaixa(Caixa caixa) throws SQLException {
		
		String dml = "insert into caixa (categoria_caixa, venda, compra, tipo_caixa, status_caixa, valor_caixa, data_caixa) values (?, ?, ?, ?, ?, ?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, caixa.getCategoriaCaixa().getId());
		stmt.setInt(2, caixa.getVenda().getId());
		stmt.setInt(3, caixa.getCompra().getId());
		stmt.setString(4, caixa.getTipo().getTipoCaixa());
		stmt.setString(5, caixa.getStatus().getStatusCaixa());
		stmt.setBigDecimal(6, caixa.getValor());
		stmt.setDate(7, caixa.getData());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<Caixa> listarCaixas() throws SQLException {
		
		List<Caixa> caixas = new ArrayList<Caixa>();
		
		String dql = "select * from vw_select_caixa";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Usuario usuarioCompra = new Usuario(
					rset.getInt("id_usuario_compra"),
					rset.getString("nome_usuario_compra"),
					rset.getString("email_usuario_compra"),
					rset.getString("senha_usuario_compra"),
					rset.getString("papel_usuario_compra")
					);
			
			Compra compra = new Compra(
					rset.getInt("id_compra"),
					usuarioCompra,
					rset.getDate("data_compra"),
					rset.getBigDecimal("valor_compra")
					);
			
			Usuario usuarioVenda = new Usuario(
					rset.getInt("id_usuario_venda"),
					rset.getString("nome_usuario_venda"),
					rset.getString("email_usuario_venda"),
					rset.getString("senha_usuario_venda"),
					rset.getString("papel_usuario_venda")
					);
			
			Cliente clienteVenda = new Cliente(
					rset.getInt("id_cliente_venda"),
					rset.getString("nome_cliente_venda"),
					rset.getString("telefone_cliente_venda")
					);
			
			Venda venda = new Venda(
					rset.getInt("id_venda"),
					clienteVenda,
					usuarioVenda,
					rset.getDate("data_venda"),
					rset.getBigDecimal("valor_venda"),
					StatusVenda.valueOf(rset.getString("status_venda"))
					);
			
			CategoriaCaixa categoriaCaixa = new CategoriaCaixa(
					rset.getInt("id_categoriacaixa"),
					rset.getString("nome_categoriacaixa"),
					rset.getString("descricao_categoriacaixa")
					);
			
			Caixa caixa = new Caixa(
					rset.getInt("id_caixa"),
					categoriaCaixa,
					compra,
					venda,
					TipoCaixa.valueOf(rset.getString("tipo_caixa")),
					StatusCaixa.valueOf(rset.getString("status_caixa")),
					rset.getBigDecimal("valor_caixa"),
					rset.getDate("data_caixa")
					);
			
			caixas.add(caixa);
			
		}
		
		rset.close();
		stmt.close();
		
		return caixas;
		
	}
	
	public void atualizarCaixa(Caixa caixa) throws SQLException {
		
		String dml = "update caixa set categoria_caixa = ?, venda = ?, compra = ?, tipo_caixa = ?, status_caixa = ?, valor_caixa = ?, data_caixa = ? where id_caixa = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, caixa.getCategoriaCaixa().getId());
		stmt.setInt(2, caixa.getVenda().getId());
		stmt.setInt(3, caixa.getCompra().getId());
		stmt.setString(4, caixa.getTipo().getTipoCaixa());
		stmt.setString(5, caixa.getStatus().getStatusCaixa());
		stmt.setBigDecimal(6, caixa.getValor());
		stmt.setDate(7, caixa.getData());
		stmt.setInt(8, caixa.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirCaixa(Integer id) throws SQLException {
		
		String dml = "delete from caixa where id_caixa = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
