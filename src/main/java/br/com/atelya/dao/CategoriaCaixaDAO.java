package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.CategoriaCaixa;

public class CategoriaCaixaDAO {
	
	private Connection connection;
	
	public CategoriaCaixaDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addCategoriaCaixa(CategoriaCaixa categoriaCaixa) throws SQLException {
		
		String dml = "insert into categoria_caixa (nome_categoriacaixa, descricao_categoriacaixa) values (?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, categoriaCaixa.getNome());
		stmt.setString(2, categoriaCaixa.getDescricao());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<CategoriaCaixa> listarCategoriasCaixa() throws SQLException {
		
		List<CategoriaCaixa> categoriasCaixa = new ArrayList<CategoriaCaixa>();
		
		String dql = "select * from categoria_caixa";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Integer id = rset.getInt("id_categoriacaixa");
			String nome = rset.getString("nome_categoriacaixa");
			String descricao = rset.getString("descricao_categoriacaixa");
			CategoriaCaixa categoriaCaixa = new CategoriaCaixa(id, nome, descricao);
			
			categoriasCaixa.add(categoriaCaixa);
			
		}
		
		rset.close();
		stmt.close();
		
		return categoriasCaixa;
		
	}
	
	public void atualizarCategoriaCaixa(CategoriaCaixa categoriaCaixa) throws SQLException {
		
		String dml = "update categoria_caixa set nome_categoriacaixa = ?, descricao_categoriacaixa = ? where id_categoriacaixa = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, categoriaCaixa.getNome());
		stmt.setString(2, categoriaCaixa.getDescricao());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirCategoriaCaixa(Integer id) throws SQLException {
		
		String dml = "delete from categoria_caixa where id_categoriacaixa = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
