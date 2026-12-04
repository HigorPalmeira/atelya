package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Cliente;
import br.com.atelya.model.Usuario;
import br.com.atelya.model.Venda;
import br.com.atelya.model.enums.StatusVenda;

public class VendaDAO {
	
	private Connection connection;
	
	public VendaDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addVenda(Venda venda) throws SQLException {
		
		String dml = "insert into venda (cliente, usuario, data_venda, valor_venda, status_venda) values (?, ?, ?, ?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, venda.getCliente().getId());
		stmt.setInt(2, venda.getUsuario().getId());
		stmt.setDate(3, venda.getData());
		stmt.setBigDecimal(4, venda.getValor());
		stmt.setString(5, venda.getStatus().getStatusVenda());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<Venda> listarVendas() throws SQLException {
		
		List<Venda> vendas = new ArrayList<Venda>();
		
		String dql = "select * from vw_select_venda";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Cliente cliente = new Cliente(
					rset.getInt("id_cliente_venda"),
					rset.getString("nome_cliente_venda"),
					rset.getString("telefone_cliente_venda")
					);
			
			Usuario usuario = new Usuario(
					rset.getInt("id_usuario_venda"),
					rset.getString("nome_usuario_venda"),
					rset.getString("email_usuario_venda"),
					null,
					rset.getString("papel_usuario_venda")
					);
			
			Venda venda = new Venda(
					rset.getInt("id_venda"),
					cliente,
					usuario,
					rset.getDate("data_venda"),
					rset.getBigDecimal("valor_venda"),
					StatusVenda.valueOf(rset.getString("status_venda"))
					);
			
			vendas.add(venda);
			
		}
		
		rset.close();
		stmt.close();
		
		return vendas;
		
	}
	
	public void atualizarVenda(Venda venda) throws SQLException {
		
		String dml = "update venda set cliente = ?, usuario = ?, data_venda = ?, valor_venda = ?, status_venda = ? where id_venda = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, venda.getCliente().getId());
		stmt.setInt(2, venda.getUsuario().getId());
		stmt.setDate(3, venda.getData());
		stmt.setBigDecimal(4, venda.getValor());
		stmt.setString(5, venda.getStatus().getStatusVenda());
		stmt.setInt(6, venda.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirVenda(Integer id) throws SQLException {
		
		String dml = "delete from venda where id_venda = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
