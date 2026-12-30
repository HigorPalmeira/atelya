package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Cor;

public class CorDAO {

	private Connection connection;

	public CorDAO(Connection connection) {
		this.connection = connection;
	}

	public void addCor(Cor cor) throws SQLException {

		String dml = "insert into cor (nome_cor) values (?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, cor.getNome());
	
			stmt.executeUpdate();

		}

	}

	public List<Cor> listarCores() throws SQLException {

		List<Cor> cores = new ArrayList<>();

		String dql = "select * from vw_cor";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
		
				Integer id = rset.getInt("id_cor");
				String nome = rset.getString("nome_cor");
				Cor cor = new Cor(id, nome);
		
				cores.add(cor);
		
			}

		}

		return cores;

	}
	
	public Cor buscarCorPorId(Integer id) throws SQLException {
		
		Cor cor = null;
		
		String dql = "select * from vw_cor where id_cor = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					cor = new Cor(
							rset.getInt("id_cor"),
							rset.getString("nome_cor")
							);
					
				}
				
			}
			
		}
		
		return cor;
		
	}

	public void atualizarCor(Cor cor) throws SQLException {

		String dml = "update cor set nome_cor = ? where id_cor = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, cor.getNome());
			stmt.setInt(2, cor.getId());
	
			stmt.executeUpdate();
			
		}

	}

	public void excluirCor(Integer id) throws SQLException {

		String dml = "{call sp_excluir_cor(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {
	
			stmt.setInt(1, id);
	
			stmt.execute();
			
		}

	}

}
