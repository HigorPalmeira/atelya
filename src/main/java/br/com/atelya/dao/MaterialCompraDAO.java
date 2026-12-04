package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Compra;
import br.com.atelya.model.Cor;
import br.com.atelya.model.Material;
import br.com.atelya.model.MaterialCompra;
import br.com.atelya.model.TipoMaterial;
import br.com.atelya.model.Usuario;

public class MaterialCompraDAO {
	
	private Connection connection;
	
	public MaterialCompraDAO(Connection connection) {
		this.connection = connection;
	}
	
	public void addMaterialCompra(MaterialCompra materialCompra) throws SQLException {
		
		String dml = "insert into material_compra (compra, material, valor_unitario_materialcompra, quantidade_materialcompra) values (?, ?, ?, ?)";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, materialCompra.getCompra().getId());
		stmt.setInt(2, materialCompra.getMaterial().getId());
		stmt.setBigDecimal(3, materialCompra.getValorUnitario());
		stmt.setInt(4, materialCompra.getQuantidade());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<MaterialCompra> listarMateriaisCompra() throws SQLException {
		
		List<MaterialCompra> materiaisCompra = new ArrayList<MaterialCompra>();
		
		String dql = "select * from vw_select_materialcompra";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Cor corMaterial = new Cor(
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
					corMaterial, 
					rset.getString("nome_material"), 
					rset.getString("descricao_material"),
					rset.getInt("quantidade_material"),
					rset.getString("unidade_medida_material"),
					rset.getBigDecimal("valor_material")
					);
			
			Usuario usuarioCompra = new Usuario(
					rset.getInt("id_usuario_compra"),
					rset.getString("nome_usuario_compra"),
					rset.getString("email_usuario_compra"),
					rset.getString("senha_usuario_compra"),
					rset.getString("papel_usuario_compra")
					);
			
			Compra compra = new Compra(
					rset.getInt("id_compra"),
					usuarioCompra,
					rset.getDate("data_compra"),
					rset.getBigDecimal("valor_compra")
					);
			
			MaterialCompra materialCompra = new MaterialCompra(
					material, 
					compra, 
					rset.getBigDecimal("valor_unitario_materialcompra"), 
					rset.getInt("quantidade_materialcompra")
					);
			
			materiaisCompra.add(materialCompra);
			
		}
		
		rset.close();
		stmt.close();
		
		return materiaisCompra;
		
	}
	
	public void atualizarMaterialCompra(MaterialCompra materialCompra) throws SQLException {
		
		String dml = "update material_compra set valor_unitario_materialcompra = ?, quantidade_materialcompra = ? where compra = ? and material = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setBigDecimal(1, materialCompra.getValorUnitario());
		stmt.setInt(2, materialCompra.getQuantidade());
		stmt.setInt(3, materialCompra.getCompra().getId());
		stmt.setInt(4, materialCompra.getMaterial().getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirMaterialCompra(Compra compra, Material material) throws SQLException {
		
		String dml = "delete from material_compra where compra = ? and material = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, compra.getId());
		stmt.setInt(2, material.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}

}
