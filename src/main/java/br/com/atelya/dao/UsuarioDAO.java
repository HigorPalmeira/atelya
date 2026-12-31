package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Usuario;

public class UsuarioDAO {

	private Connection connection;

	public UsuarioDAO(Connection connection) {
		this.connection = connection;
	}

	public void addUsuario(Usuario usuario) throws SQLException {

		String dml = "insert into usuario (nome_usuario, email_usuario, senha_usuario, papel_usuario) values (?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setString(1, usuario.getNome());
			stmt.setString(2, usuario.getEmail());
			stmt.setString(3, usuario.getSenha());
			stmt.setString(4, usuario.getPapel());
	
			stmt.executeUpdate();

		}

	}

	public List<Usuario> listarUsuarios() throws SQLException {

		List<Usuario> usuarios = new ArrayList<>();

		String dql = "select * from vw_usuario";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Integer id = rset.getInt("id_usuario");
				String nome = rset.getString("nome_usuario");
				String email = rset.getString("email_usuario");
				String papel = rset.getString("papel_usuario");
				Usuario usuario = new Usuario(id, nome, email, papel);
	
				usuarios.add(usuario);
	
			}

		}

		return usuarios;

	}
	
	public Usuario buscarUsuarioPorId(Integer id) throws SQLException {
		
		Usuario usuario = null;
		
		String dql = "select * from vw_usuario where id_usuario = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					usuario = new Usuario(
							rset.getInt("id_usuario"),
							rset.getString("nome_usuario"),
							rset.getString("email_usuario"),
							rset.getString("papel_usuario")
							);
					
				}
				
			}
			
		}
		
		return usuario;
		
	}

	public void atualizarUsuario(Usuario usuario) throws SQLException {

		String dml = "update usuario set nome_usuario = ?, email_usuario = ?, senha_usuario = ?, papel_usuario = ? where id_usuario = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setString(1, usuario.getNome());
			stmt.setString(2, usuario.getEmail());
			stmt.setString(3, usuario.getSenha());
			stmt.setString(4, usuario.getPapel());
			stmt.setInt(5, usuario.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirUsuario(Integer id) throws SQLException {

		String dml = "{call sp_excluir_usuario(?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {

			stmt.setInt(1, id);
	
			stmt.execute();

		}

	}

}
