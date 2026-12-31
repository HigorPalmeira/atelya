package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Compra;
import br.com.atelya.model.Material;
import br.com.atelya.model.MaterialCompra;

public class MaterialCompraDAO {

	private Connection connection;

	public MaterialCompraDAO(Connection connection) {
		this.connection = connection;
	}

	public void addMaterialCompra(MaterialCompra materialCompra) throws SQLException {

		String dml = "insert into material_compra (compra, material, valor_unitario_materialcompra, quantidade_materialcompra) values (?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, materialCompra.getCompra().getId());
			stmt.setInt(2, materialCompra.getMaterial().getId());
			stmt.setBigDecimal(3, materialCompra.getValorUnitario());
			stmt.setInt(4, materialCompra.getQuantidade());
	
			stmt.executeUpdate();

		}

	}

	public List<MaterialCompra> listarMateriaisCompra() throws SQLException {

		List<MaterialCompra> materiaisCompra = new ArrayList<>();

		String dql = "select * from vw_materialcompra";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Material material = new Material(
						rset.getInt("id_material"),
						rset.getString("nome_material"),
						rset.getString("descricao_material"),
						rset.getInt("quantidade_material"),
						rset.getString("unidade_medida_material"),
						rset.getBigDecimal("valor_material")
						);
	
				Compra compra = new Compra(
						rset.getInt("id_compra"),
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

		}

		return materiaisCompra;

	}
	
	public MaterialCompra buscarMaterialCompraPorCompraEMaterial(Integer idCompra, Integer idMaterial) throws SQLException {
		
		MaterialCompra materialCompra = null;
		
		String dql = "select * from vw_materialcompra where id_compra = ? and id_material = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, idCompra);
			stmt.setInt(2, idMaterial);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Material material = new Material(
							rset.getInt("id_material"),
							rset.getString("nome_material"),
							rset.getString("descricao_material"),
							rset.getInt("quantidade_material"),
							rset.getString("unidade_medida_material"),
							rset.getBigDecimal("valor_material")
							);
		
					Compra compra = new Compra(
							rset.getInt("id_compra"),
							rset.getDate("data_compra"),
							rset.getBigDecimal("valor_compra")
							);
		
					materialCompra = new MaterialCompra(
							material,
							compra,
							rset.getBigDecimal("valor_unitario_materialcompra"),
							rset.getInt("quantidade_materialcompra")
							);
					
				}
				
			}
			
		}
		
		return materialCompra;
		
	}

	public void atualizarMaterialCompra(MaterialCompra materialCompra) throws SQLException {

		String dml = "update material_compra set valor_unitario_materialcompra = ?, quantidade_materialcompra = ? where compra = ? and material = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setBigDecimal(1, materialCompra.getValorUnitario());
			stmt.setInt(2, materialCompra.getQuantidade());
			stmt.setInt(3, materialCompra.getCompra().getId());
			stmt.setInt(4, materialCompra.getMaterial().getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirMaterialCompra(Compra compra, Material material) throws SQLException {

		String dml = "{call sp_excluir_materialcompra(?, ?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, compra.getId());
			stmt.setInt(2, material.getId());
	
			stmt.execute();

		}

	}

}
