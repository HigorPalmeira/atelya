package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Peca;
import br.com.atelya.model.PecaImagem;

public class PecaImagemDAO {

	private Connection connection;

	public PecaImagemDAO(Connection connection) {
		this.connection = connection;
	}

	public void addPecaImagem(PecaImagem pecaImagem) throws SQLException {

		String dml = "insert into peca_imagem (peca, url_pecaimagem, tipo_imagem_pecaimagem) values (?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, pecaImagem.getPeca().getId());
			stmt.setString(2, pecaImagem.getUrl());
			stmt.setString(3, pecaImagem.getTipoImagem());
	
			stmt.executeUpdate();

		}

	}

	public List<PecaImagem> listarPecasImagem() throws SQLException {

		List<PecaImagem> pecasImagem = new ArrayList<>();

		String dql = "select * from vw_pecaimagem";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Peca peca = new Peca(
						rset.getInt("id_peca"),
						rset.getString("nome_peca"),
						rset.getString("descricao_peca")
						);
	
				PecaImagem pecaImagem = new PecaImagem(
						rset.getInt("id_pecaimagem"),
						peca,
						rset.getString("url_pecaimagem"),
						rset.getString("tipo_imagem_pecaimagem")
						);
	
				pecasImagem.add(pecaImagem);
	
			}

		}

		return pecasImagem;

	}
	
	public PecaImagem buscarPecaImagemPorId(Integer id) throws SQLException {
		
		PecaImagem pecaImagem = null;
		
		String dql = "select * from vw_pecaimagem where id_pecaimagem = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Peca peca = new Peca(
							rset.getInt("id_peca"),
							rset.getString("nome_peca"),
							rset.getString("descricao_peca")
							);
		
					pecaImagem = new PecaImagem(
							rset.getInt("id_pecaimagem"),
							peca,
							rset.getString("url_pecaimagem"),
							rset.getString("tipo_imagem_pecaimagem")
							);
					
				}
				
			}
			
		}
		
		return pecaImagem;
		
	}

	public void atualizarPecaImagem(PecaImagem pecaImagem) throws SQLException {

		String dml = "update peca_imagem set peca = ?, url_pecaimagem = ?, tipo_imagem_pecaimagem = ? where id_pecaimagem = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setInt(1, pecaImagem.getPeca().getId());
			stmt.setString(2, pecaImagem.getUrl());
			stmt.setString(3, pecaImagem.getTipoImagem());
			stmt.setInt(4, pecaImagem.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirPecaImagem(Integer id) throws SQLException {

		String dml = "{call sp_excluir_pecaimagem(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {
	
			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
