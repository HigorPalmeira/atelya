package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Peca;

public class PecaDAO {

	private Connection connection;

	public PecaDAO(Connection connection) {
		this.connection = connection;
	}

	public void addPeca(Peca peca) throws SQLException {

		String dml = "insert into peca (nome_peca, descricao_peca) values (?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setString(1, peca.getNome());
			stmt.setString(2, peca.getDescricao());
	
			stmt.executeUpdate();

		}

	}

	public List<Peca> listarPecas() throws SQLException {

		List<Peca> pecas = new ArrayList<>();

		String dql = "select * from vw_peca";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Integer id = rset.getInt("id_peca");
				String nome = rset.getString("nome_peca");
				String descricao = rset.getString("descricao_peca");
				Peca peca = new Peca(id, nome, descricao);
	
				pecas.add(peca);
	
			}

		}

		return pecas;

	}
	
	public Peca buscarPecaPorId(Integer id) throws SQLException {
		
		Peca peca = null;
		
		String dql = "select * from vw_peca where id_peca = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					peca = new Peca(
							rset.getInt("id_peca"),
							rset.getString("nome_peca"),
							rset.getString("descricao_peca")
							);
					
				}
				
			}
			
		}
		
		return peca;
		
	}

	public void atualizarPeca(Peca peca) throws SQLException {

		String dml = "update peca set nome_peca = ?, descricao_peca = ? where id_peca = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, peca.getNome());
			stmt.setString(2, peca.getDescricao());
			stmt.setInt(3, peca.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirPeca(Integer id) throws SQLException {

		String dml = "{call sp_excluir_peca(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {
	
			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
