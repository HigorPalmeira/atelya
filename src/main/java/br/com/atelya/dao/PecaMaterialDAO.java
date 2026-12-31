package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Material;
import br.com.atelya.model.PecaMaterial;
import br.com.atelya.model.Producao;
import br.com.atelya.model.enums.StatusProducao;

public class PecaMaterialDAO {

	private Connection connection;

	public PecaMaterialDAO(Connection connection) {
		this.connection = connection;
	}

	public void addPecaMaterial(PecaMaterial pecaMaterial) throws SQLException {

		String dml = "insert into peca_material (material, producao, quantidade_pecamaterial) values (?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setInt(1, pecaMaterial.getMaterial().getId());
			stmt.setInt(2, pecaMaterial.getProducao().getId());
			stmt.setInt(3, pecaMaterial.getQuantidade());
	
			stmt.executeUpdate();

		}

	}
	
	public List<PecaMaterial> listarPecaMateriais() throws SQLException {
		
		List<PecaMaterial> listaPecaMateriais = new ArrayList<>();
		
		String dql = "select * from vw_pecamaterial";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {
			
			while(rset.next()) {
				
				Producao producao = new Producao(
						rset.getInt("id_producao"),
						rset.getInt("tempo_gasto_producao"),
						rset.getBigDecimal("peso_final_producao"),
						rset.getDate("data_producao"),
						StatusProducao.valueOf(rset.getString("status_producao")),
						rset.getString("tamanho_producao")
						);
				
				Material material = new Material(
						rset.getInt("id_material"),
						rset.getString("nome_material"),
						rset.getString("descricao_material"),
						rset.getInt("quantidade_material"),
						rset.getString("unidade_medida_material"),
						rset.getBigDecimal("valor_material")
						);
				
				PecaMaterial pecaMaterial = new PecaMaterial(
						producao, 
						material, 
						rset.getInt("quantidade_pecamaterial"));
				
				listaPecaMateriais.add(pecaMaterial);
				
			}
			
		}
		
		return listaPecaMateriais;
		
	}
	
	public PecaMaterial buscarPecaMaterialPorProducaoEMaterial(Integer idProducao, Integer idMaterial) throws SQLException {
		
		PecaMaterial pecaMaterial = null;
		
		String dql = "select * from vw_pecaimagem where id_producao = ? and id_material = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, idProducao);
			stmt.setInt(2, idMaterial);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Producao producao = new Producao(
							rset.getInt("id_producao"),
							rset.getInt("tempo_gasto_producao"),
							rset.getBigDecimal("peso_final_producao"),
							rset.getDate("data_producao"),
							StatusProducao.valueOf(rset.getString("status_producao")),
							rset.getString("tamanho_producao")
							);
					
					Material material = new Material(
							rset.getInt("id_material"),
							rset.getString("nome_material"),
							rset.getString("descricao_material"),
							rset.getInt("quantidade_material"),
							rset.getString("unidade_medida_material"),
							rset.getBigDecimal("valor_material")
							);
					
					pecaMaterial = new PecaMaterial(
							producao, 
							material, 
							rset.getInt("quantidade_pecamaterial"));
					
				}
				
			}
			
		}
		
		return pecaMaterial;
		
	}

	public void atualizarPecaMaterial(PecaMaterial pecaMaterial) throws SQLException {

		String dml = "update peca_material set quantidade_pecamaterial = ? where material = ? and producao = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setInt(1, pecaMaterial.getQuantidade());
			stmt.setInt(2, pecaMaterial.getMaterial().getId());
			stmt.setInt(3, pecaMaterial.getProducao().getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirPecaMaterial(Material material, Producao producao) throws SQLException {

		String dml = "{call sp_excluir_pecamaterial(?, ?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {
	
			stmt.setInt(1, material.getId());
			stmt.setInt(2, producao.getId());
	
			stmt.execute();

		}

	}

}
