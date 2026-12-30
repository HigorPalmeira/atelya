package br.com.atelya.dao;

import java.sql.CallableStatement;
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

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, cliente.getNome());
			stmt.setString(2, cliente.getTelefone());
	
			stmt.executeUpdate();

		}

	}

	public List<Cliente> listarClientes() throws SQLException {

		List<Cliente> clientes = new ArrayList<>();

		String dql = "select * from vw_cliente";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Integer id = rset.getInt("id_cliente");
				String nome = rset.getString("nome_cliente");
				String telefone = rset.getString("telefone_cliente");
				Cliente cliente = new Cliente(id, nome, telefone);
	
				clientes.add(cliente);
	
			}

		}

		return clientes;

	}
	
	public Cliente buscarClienteAtivoPorId(Integer id) throws SQLException {
		
		Cliente cliente = null;
		
		String dql = "select * from vw_cliente where id_cliente = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					cliente = new Cliente(
							rset.getInt("id_cliente"),
							rset.getString("nome_cliente"),
							rset.getString("telefone_cliente")
							);
					
				}
				
			}
			
		}
		
		return cliente;
		
	}

	public void atualizarCliente(Cliente cliente) throws SQLException {

		String dml = "update cliente set nome_cliente = ?, telefone_cliente = ? where id_cliente = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, cliente.getNome());
			stmt.setString(2, cliente.getTelefone());
			stmt.setInt(3, cliente.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirCliente(Integer id) throws SQLException {

		String dml = "{call sp_excluir_cliente(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
