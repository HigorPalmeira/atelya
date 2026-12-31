package br.com.atelya.dao;

import java.sql.CallableStatement;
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

		String dml = "insert into tipo_material (nome_tipomaterial) values (?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setString(1, tipoMaterial.getNome());
	
			stmt.executeUpdate();

		}

	}

	public List<TipoMaterial> listarTiposMaterial() throws SQLException {

		List<TipoMaterial> tiposMaterial = new ArrayList<>();

		String dql = "select * from vw_tipomaterial";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Integer id = rset.getInt("id_tipomaterial");
				String nome = rset.getString("nome_tipomaterial");
				TipoMaterial tipoMaterial = new TipoMaterial(id, nome);
	
				tiposMaterial.add(tipoMaterial);
	
			}

		}

		return tiposMaterial;

	}
	
	public TipoMaterial buscarTipoMaterialPorId(Integer id) throws SQLException {

		TipoMaterial tipoMaterial = null;

		String dql = "select * from vw_tipomaterial where id_tipomaterial = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dql)) {

			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if(rset.next()) {
					
					tipoMaterial = new TipoMaterial(
							rset.getInt("id_tipomaterial"),
							rset.getString("nome_tipomaterial")
							);
					
				}

			}

		}

		return tipoMaterial;

	}

	public void atualizarTipoMaterial(TipoMaterial tipoMaterial) throws SQLException {

		String dml = "update tipo_material set nome_tipomaterial = ? where id_tipomaterial = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, tipoMaterial.getNome());
			stmt.setInt(2, tipoMaterial.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirTipoMaterial(Integer id) throws SQLException {

		String dml = "{call sp_excluir_tipomaterial(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
