package br.com.atelya.dao;

import java.sql.CallableStatement;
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

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, venda.getCliente().getId());
			stmt.setInt(2, venda.getUsuario().getId());
			stmt.setDate(3, venda.getData());
			stmt.setBigDecimal(4, venda.getValor());
			stmt.setString(5, venda.getStatus().getStatusVenda());
	
			stmt.executeUpdate();

		}

	}

	public List<Venda> listarVendas() throws SQLException {

		List<Venda> vendas = new ArrayList<>();

		String dql = "select * from vw_venda";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Cliente cliente = new Cliente(
						rset.getInt("id_cliente"),
						rset.getString("nome_cliente"),
						rset.getString("telefone_cliente")
						);
	
				Usuario usuario = null;
				Integer idUsuario = rset.getInt("id_usuario"); 
				if (idUsuario != -1) {
					usuario = new Usuario(
							idUsuario,
							rset.getString("nome_usuario"),
							rset.getString("email_usuario"),
							rset.getString("papel_usuario")
							);
				}
	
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

		}

		return vendas;

	}
	
	public Venda buscarVendaPorId(Integer id) throws SQLException {
		
		Venda venda = null;
		
		String dql = "select * from vw_venda where id_venda = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Cliente cliente = new Cliente(
							rset.getInt("id_cliente"),
							rset.getString("nome_cliente"),
							rset.getString("telefone_cliente")
							);
		
					Usuario usuario = null;
					Integer idUsuario = rset.getInt("id_usuario"); 
					if (idUsuario != -1) {
						usuario = new Usuario(
								idUsuario,
								rset.getString("nome_usuario"),
								rset.getString("email_usuario"),
								rset.getString("papel_usuario")
								);
					}
		
					venda = new Venda(
							rset.getInt("id_venda"),
							cliente,
							usuario,
							rset.getDate("data_venda"),
							rset.getBigDecimal("valor_venda"),
							StatusVenda.valueOf(rset.getString("status_venda"))
							);
					
				}
				
			}
			
		}
		
		return venda;
		
	}

	public void atualizarVenda(Venda venda) throws SQLException {

		String dml = "update venda set cliente = ?, usuario = ?, data_venda = ?, valor_venda = ?, status_venda = ? where id_venda = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, venda.getCliente().getId());
			stmt.setInt(2, venda.getUsuario().getId());
			stmt.setDate(3, venda.getData());
			stmt.setBigDecimal(4, venda.getValor());
			stmt.setString(5, venda.getStatus().getStatusVenda());
			stmt.setInt(6, venda.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirVenda(Integer id) throws SQLException {

		String dml = "{call sp_excluir_venda(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
