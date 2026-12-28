package br.com.atelya.dao;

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

		PreparedStatement stmt = connection.prepareStatement(dml);

		stmt.setString(1, cor.getNome());

		stmt.executeUpdate();

		stmt.close();

	}

	public List<Cor> listarCores() throws SQLException {

		List<Cor> cores = new ArrayList<>();

		String dql = "select * from cor";

		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();

		while(rset.next()) {

			Integer id = rset.getInt("id_cor");
			String nome = rset.getString("nome_cor");
			Cor cor = new Cor(id, nome);

			cores.add(cor);

		}

		rset.close();
		stmt.close();

		return cores;

	}

	public void atualizarCor(Cor cor) throws SQLException {

		String dml = "update cor set nome_cor = ? where id_cor = ?";

		PreparedStatement stmt = connection.prepareStatement(dml);

		stmt.setString(1, cor.getNome());
		stmt.setInt(2, cor.getId());

		stmt.executeUpdate();
		stmt.close();

	}

	public void excluirCor(Integer id) throws SQLException {

		String dml = "delete from cor where id_cor = ?";

		PreparedStatement stmt = connection.prepareStatement(dml);

		stmt.setInt(1, id);

		stmt.executeUpdate();
		stmt.close();

	}

}
