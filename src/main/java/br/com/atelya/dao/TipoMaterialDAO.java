package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.TipoMaterial;

public class TipoMaterialDAO {
	
	private Connection connection;
	
	public TipoMaterialDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addTipoMaterial(TipoMaterial tipoMaterial) throws SQLException {
		
		String dml = "insert into tipo_material (nome_tipomaterial, descricao_tipomaterial) values (?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, tipoMaterial.getNome());
		stmt.setString(2, tipoMaterial.getDescricao());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<TipoMaterial> listarTiposMaterial() throws SQLException {
		
		List<TipoMaterial> tiposMaterial = new ArrayList<TipoMaterial>();
		
		String dql = "select * from tipo_material";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Integer id = rset.getInt("id_tipomaterial");
			String nome = rset.getString("nome_tipomaterial");
			String descricao = rset.getString("descricao_tipomaterial");
			TipoMaterial tipoMaterial = new TipoMaterial(id, nome, descricao);
			
			tiposMaterial.add(tipoMaterial);
			
		}
		
		rset.close();
		stmt.close();
		
		return tiposMaterial;
		
	}
	
	public void atualizarTipoMaterial(TipoMaterial tipoMaterial) throws SQLException {
		
		String dml = "update tipo_material set nome_tipomaterial = ?, descricao_tipomaterial = ? where id_tipomaterial = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setString(1, tipoMaterial.getNome());
		stmt.setString(2, tipoMaterial.getDescricao());
		stmt.setInt(3, tipoMaterial.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirTipoMaterial(Integer id) throws SQLException {
		
		String dml = "delete from tipo_material where id_tipomaterial = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
