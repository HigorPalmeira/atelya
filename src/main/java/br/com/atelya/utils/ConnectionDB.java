package br.com.atelya.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
	
	private static final String URL = "jdbc:mysql://localhost:3306/atelyadb?useUnicode=true&characterEncoding=UTF-8&allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
	private static final String USER = "atelyadbuser";
	private static final String PASSWORD = "atelyadbuser";
	
	public static Connection getConnection() throws SQLException {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		} catch (ClassNotFoundException ex) {
			
			throw new RuntimeException("Registrar Drive manualmente", ex);
			
		}
		
		try {
			
			return DriverManager.getConnection(URL, USER, PASSWORD);
			
		} catch (SQLException ex) {
			
			throw new RuntimeException("Erro ao conectar ao banco de dados", ex);
			
		}
		
	}
	
	public static void main(String[] args) {
		
		try {
			
			Connection connection = getConnection();
			
			if (connection != null) {
				System.out.println("Conexao feita!");
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
	}

}
