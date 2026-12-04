package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Cor;
import br.com.atelya.model.Material;
import br.com.atelya.model.TipoMaterial;

public class MaterialDAO {
	
	private Connection connection;
	
	public MaterialDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addMaterial(Material material) throws SQLException {
		
		String dml = "insert into material (tipo_material, cor, nome_material, descricao_material, quantidade_material, unidade_medida_material, valor_material) values (?, ?, ?, ?, ?, ?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, material.getTipoMaterial().getId());
		stmt.setInt(2, material.getCor().getId());
		stmt.setString(3, material.getNome());
		stmt.setString(4, material.getDescricao());
		stmt.setInt(5, material.getQuantidade());
		stmt.setString(6, material.getUnidadeMedida());
		stmt.setBigDecimal(7, material.getValor());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<Material> listarMateriais() throws SQLException {
		
		List<Material> materiais = new ArrayList<Material>();
		
		String dql = "select * from vw_select_material";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Cor cor = new Cor(
					rset.getInt("id_cor_material"),
					rset.getString("nome_cor_material"),
					rset.getString("descricao_cor_material")
					);
			
			TipoMaterial tipoMaterial = new TipoMaterial(
					rset.getInt("id_tipomaterial_material"),
					rset.getString("nome_tipomaterial_material"),
					rset.getString("descricao_tipomaterial_material")
					);
			
			Material material = new Material(
					rset.getInt("id_material"),
					tipoMaterial,
					cor,
					rset.getString("nome_material"),
					rset.getString("descricao_material"),
					rset.getInt("quantidade_material"),
					rset.getString("unidade_medida_material"),
					rset.getBigDecimal("valor_material")
					);
			
			materiais.add(material);
			
		}
		
		rset.close();
		stmt.close();
		
		return materiais;
		
	}
	
	public void atualizarMaterial(Material material) throws SQLException {
		
		String dml = "update material set tipo_material = ?, cor = ?, nome_material = ?, descricao_material = ?, quantidade_material = ?, unidade_medida_material = ?, valor_material = ? where id_material = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, material.getTipoMaterial().getId());
		stmt.setInt(2, material.getCor().getId());
		stmt.setString(3, material.getNome());
		stmt.setString(4, material.getDescricao());
		stmt.setInt(5, material.getQuantidade());
		stmt.setString(6, material.getUnidadeMedida());
		stmt.setBigDecimal(7, material.getValor());
		stmt.setInt(8, material.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirMaterial(Integer id) throws SQLException {
		
		String dml = "delete from material where id_material = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, id);
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
