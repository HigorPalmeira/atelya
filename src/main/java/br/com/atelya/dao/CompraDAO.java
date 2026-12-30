package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Compra;
import br.com.atelya.model.Usuario;

public class CompraDAO {

	private Connection connection;

	public CompraDAO(Connection connection) {
		this.connection = connection;
	}

	public void addCompra(Compra compra) throws SQLException {

		String dml = "insert into compra (usuario, data_compra, valor_compra) values (?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, compra.getUsuario().getId());
			stmt.setDate(2, compra.getData());
			stmt.setBigDecimal(3, compra.getValor());
	
			stmt.executeUpdate();

		}

	}

	public List<Compra> listarCompras() throws SQLException {

		List<Compra> compras = new ArrayList<>();

		String dql = "select * from vw_compra";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Usuario usuario = null;
				Integer idUsuario = rset.getInt("id_usuario_compra");
				if (idUsuario != -1) {
					usuario = new Usuario(
							idUsuario,
							rset.getString("nome_usuario_compra"),
							rset.getString("email_usuario_compra"),
							rset.getString("papel_usuario_compra")
							);					
				}
	
				Compra compra = new Compra(
						rset.getInt("id_compra"),
						usuario,
						rset.getDate("data_compra"),
						rset.getBigDecimal("valor_compra")
						);
	
				compras.add(compra);
	
			}

		}

		return compras;

	}
	
	public Compra buscarCompraPorId(Integer id) throws SQLException {
		
		Compra compra = null;
		
		String dql = "select * from vw_compra where id_compra = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Usuario usuario = null;
					Integer idUsuario = rset.getInt("id_usuario_compra");
					if (idUsuario != -1) {
						usuario = new Usuario(
								idUsuario,
								rset.getString("nome_usuario_compra"),
								rset.getString("email_usuario_compra"),
								rset.getString("papel_usuario_compra")
								);					
					}
		
					compra = new Compra(
							rset.getInt("id_compra"),
							usuario,
							rset.getDate("data_compra"),
							rset.getBigDecimal("valor_compra")
							);
					
				}
				
			}
			
		}
		
		return compra;
		
	}

	public void atualizarCompra(Compra compra) throws SQLException {

		String dml = "update compra set usuario = ?, data_compra = ?, valor_compra = ? where id_compra = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, compra.getUsuario().getId());
			stmt.setDate(2, compra.getData());
			stmt.setBigDecimal(3, compra.getValor());
			stmt.setInt(4, compra.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirCompra(Integer id) throws SQLException {

		String dml = "{call sp_excluir_compra(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
