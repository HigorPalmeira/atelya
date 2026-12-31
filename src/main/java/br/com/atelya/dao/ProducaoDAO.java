package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Peca;
import br.com.atelya.model.Producao;
import br.com.atelya.model.Usuario;
import br.com.atelya.model.enums.StatusProducao;

public class ProducaoDAO {

	private Connection connection;

	public ProducaoDAO(Connection connection) {
		this.connection = connection;
	}

	public void addProducao(Producao producao) throws SQLException {

		String dml = "insert into producao (peca, usuario, tempo_gasto_producao, peso_final_producao, data_producao, status_producao, tamanho_producao) values (?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setInt(1, producao.getPeca().getId());
			stmt.setInt(2, producao.getUsuario().getId());
			stmt.setInt(3, producao.getTempoGasto());
			stmt.setBigDecimal(4, producao.getPesoFinal());
			stmt.setDate(5, producao.getData());
			stmt.setString(6, producao.getStatus().getStatusProducao());
			stmt.setString(7, producao.getTamanho());
	
			stmt.executeUpdate();

		}

	}

	public List<Producao> listarProducoes() throws SQLException {

		List<Producao> producoes = new ArrayList<>();

		String dql = "select * from vw_producao";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Peca peca = new Peca(
						rset.getInt("id_peca"),
						rset.getString("nome_peca"),
						rset.getString("descricao_peca")
						);
	
				Usuario usuario = null;
				Integer idUsuario = rset.getInt("id_usuario");
				if (idUsuario != -1) {
					usuario = new Usuario(
							idUsuario,
							rset.getString("nome_usuario"),
							rset.getString("email_usuario"),
							null,
							rset.getString("papel_usuario")
							);
				}
				
				Producao producao = new Producao(
						rset.getInt("id_producao"),
						peca,
						usuario,
						rset.getInt("tempo_gasto_producao"),
						rset.getBigDecimal("peso_final_producao"),
						rset.getDate("data_producao"),
						StatusProducao.valueOf(rset.getString("status_producao")),
						rset.getString("tamanho_producao")
						);
	
				producoes.add(producao);
	
			}

		}

		return producoes;

	}
	
	public Producao buscarProducaoPorId(Integer id) throws SQLException {
		
		Producao producao = null;
		
		String dql = "select * from vw_producao where id_producao = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Peca peca = new Peca(
							rset.getInt("id_peca"),
							rset.getString("nome_peca"),
							rset.getString("descricao_peca")
							);
		
					Usuario usuario = null;
					Integer idUsuario = rset.getInt("id_usuario");
					if (idUsuario != -1) {
						usuario = new Usuario(
								idUsuario,
								rset.getString("nome_usuario"),
								rset.getString("email_usuario"),
								null,
								rset.getString("papel_usuario")
								);
					}
					
					producao = new Producao(
							rset.getInt("id_producao"),
							peca,
							usuario,
							rset.getInt("tempo_gasto_producao"),
							rset.getBigDecimal("peso_final_producao"),
							rset.getDate("data_producao"),
							StatusProducao.valueOf(rset.getString("status_producao")),
							rset.getString("tamanho_producao")
							);
					
				}
				
			}
			
		}
		
		return producao;
		
	}

	public void atualizarProducao(Producao producao) throws SQLException {

		String dml = "update producao set peca = ?, usuario = ?, tempo_gasto_producao = ?, peso_final_producao  = ?, data_producao = ?, status_producao = ?, tamanho_producao = ? where id_producao = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, producao.getPeca().getId());
			stmt.setInt(2, producao.getUsuario().getId());
			stmt.setInt(3, producao.getTempoGasto());
			stmt.setBigDecimal(4, producao.getPesoFinal());
			stmt.setDate(5, producao.getData());
			stmt.setString(6, producao.getStatus().getStatusProducao());
			stmt.setString(7, producao.getTamanho());
			stmt.setInt(8, producao.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirProducao(Integer id) throws SQLException {

		String dml = "{call sp_excluir_producao(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
