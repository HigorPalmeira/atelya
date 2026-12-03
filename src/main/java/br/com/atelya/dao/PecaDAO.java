package br.com.atelya.dao;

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
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, peca.getNome());
		stmt.setString(2, peca.getDescricao());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<Peca> listarPecas() throws SQLException {
		
		List<Peca> pecas = new ArrayList<Peca>();
		
		String dql = "select * from peca";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Integer id = rset.getInt("id_peca");
			String nome = rset.getString("nome_peca");
			String descricao = rset.getString("descricao_peca");
			Peca peca = new Peca(id, nome, descricao);
			
			pecas.add(peca);
			
		}
		
		rset.close();
		stmt.close();
		
		return pecas;
		
	}
	
	public void atualizarPeca(Peca peca) throws SQLException {
		
		String dml = "update peca set nome_peca = ?, descricao_peca = ? where id_peca = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, peca.getNome());
		stmt.setString(2, peca.getDescricao());
		stmt.setInt(3, peca.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirPeca(Integer id) throws SQLException {
		
		String dml = "delete from peca where id_peca = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
