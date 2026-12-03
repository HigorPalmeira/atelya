package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Cliente;

public class ClienteDAO {
	
	private Connection connection;
	
	public ClienteDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addCliente(Cliente cliente) throws SQLException {
		
		String dml = "insert into cliente(nome_cliente, telefone_cliente) values (?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, cliente.getNome());
		stmt.setString(2, cliente.getTelefone());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<Cliente> listarClientes() throws SQLException {
		
		List<Cliente> clientes = new ArrayList<Cliente>();
		
		String dql = "select * from cliente";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Integer id = rset.getInt("id_cliente");
			String nome = rset.getString("nome_cliente");
			String telefone = rset.getString("telefone_cliente");
			Cliente cliente = new Cliente(id, nome, telefone);
			
			clientes.add(cliente);
			
		}
		
		rset.close();
		stmt.close();
		
		return clientes;
		
	}
	
	public void atualizarCliente(Cliente cliente) throws SQLException {
		
		String dml = "update cliente set nome_cliente = ?, telefone_cliente = ? where id_cliente = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, cliente.getNome());
		stmt.setString(2, cliente.getTelefone());
		stmt.setInt(3, cliente.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirCliente(Integer id) throws SQLException {
		
		String dml = "delete from cliente where id_cliente = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
