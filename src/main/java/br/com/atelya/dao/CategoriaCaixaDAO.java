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

		String dml = "insert into categoria_caixa (nome_categoriacaixa) values (?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
			
			stmt.setString(1, categoriaCaixa.getNome());
			
			stmt.executeUpdate();			
			
		}
		
	}

	public List<CategoriaCaixa> listarCategoriasCaixa() throws SQLException {

		List<CategoriaCaixa> categoriasCaixa = new ArrayList<>();

		String dql = "select * from categoria_caixa";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {
			
			while(rset.next()) {
				
				Integer id = rset.getInt("id_categoriacaixa");
				String nome = rset.getString("nome_categoriacaixa");
				CategoriaCaixa categoriaCaixa = new CategoriaCaixa(id, nome);
				
				categoriasCaixa.add(categoriaCaixa);
				
			}

		}

		return categoriasCaixa;

	}

	public void atualizarCategoriaCaixa(CategoriaCaixa categoriaCaixa) throws SQLException {

		String dml = "update categoria_caixa set nome_categoriacaixa = ? where id_categoriacaixa = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
			
			stmt.setString(1, categoriaCaixa.getNome());
			stmt.setInt(2, categoriaCaixa.getId());
			
			stmt.executeUpdate();

		}

	}

	public void excluirCategoriaCaixa(Integer id) throws SQLException {

		String dml = "delete from categoria_caixa where id_categoriacaixa = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
			
			stmt.setInt(1, id);
			
			stmt.executeUpdate();

		}

	}

}
