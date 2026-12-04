package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.atelya.model.Material;
import br.com.atelya.model.PecaMaterial;
import br.com.atelya.model.Producao;

public class PecaMaterialDAO {

	private Connection connection;
	
	public PecaMaterialDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addPecaMaterial(PecaMaterial pecaMaterial) throws SQLException {
		
		String dml = "insert into peca_material (material, producao, quantidade_pecamaterial) values (?, ?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, pecaMaterial.getMaterial().getId());
		stmt.setInt(2, pecaMaterial.getProducao().getId());
		stmt.setInt(3, pecaMaterial.getQuantidade());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void atualizarPecaMaterial(PecaMaterial pecaMaterial) throws SQLException {
		
		String dml = "update peca_material set quantidade_pecamaterial = ? where material = ? and producao = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, pecaMaterial.getQuantidade());
		stmt.setInt(2, pecaMaterial.getMaterial().getId());
		stmt.setInt(3, pecaMaterial.getProducao().getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirPecaMaterial(Material material, Producao producao) throws SQLException {
		
		String dml = "delete from peca_material where material = ? and producao = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, material.getId());
		stmt.setInt(2, producao.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
}
