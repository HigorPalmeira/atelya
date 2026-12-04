package br.com.atelya.dao;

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
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, pecaImagem.getPeca().getId());
		stmt.setString(2, pecaImagem.getUrl());
		stmt.setString(3, pecaImagem.getTipoImagem());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<PecaImagem> listarPecasImagem() throws SQLException {
		
		List<PecaImagem> pecasImagem = new ArrayList<PecaImagem>();
		
		String dql = "select * from vw_select_pecaimagem";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Peca peca = new Peca(
					rset.getInt("id_peca_pecaimagem"),
					rset.getString("nome_peca_pecaimagem"),
					rset.getString("descricao_peca_pecaimagem")
					);
			
			PecaImagem pecaImagem = new PecaImagem(
					rset.getInt("id_pecaimagem"),
					peca,
					rset.getString("url_pecaimagem"),
					rset.getString("tipo_imagem_pecaimagem")
					);
			
			pecasImagem.add(pecaImagem);
			
		}
		
		rset.close();
		stmt.close();
		
		return pecasImagem;
		
	}
	
	public void atualizarPecaImagem(PecaImagem pecaImagem) throws SQLException {
		
		String dml = "update peca_imagem set peca = ?, url_pecaimagem = ?, tipo_imagem_pecaimagem = ? where id_pecaimagem = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, pecaImagem.getPeca().getId());
		stmt.setString(2, pecaImagem.getUrl());
		stmt.setString(3, pecaImagem.getTipoImagem());
		stmt.setInt(4, pecaImagem.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirPecaImagem(Integer id) throws SQLException {
		
		String dml = "delete from peca_imagem where id_pecaimagem = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
}
