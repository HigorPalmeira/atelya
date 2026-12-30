package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Caixa;
import br.com.atelya.model.CategoriaCaixa;
import br.com.atelya.model.Compra;
import br.com.atelya.model.Venda;
import br.com.atelya.model.enums.StatusCaixa;
import br.com.atelya.model.enums.StatusVenda;
import br.com.atelya.model.enums.TipoCaixa;

public class CaixaDAO {

	private Connection connection;

	public CaixaDAO(Connection connection) {

		this.connection = connection;

	}

	public void addCaixa(Caixa caixa) throws SQLException {

		String dml = "insert into caixa (categoria_caixa, venda, compra, tipo_caixa, status_caixa, valor_caixa, data_caixa) values (?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, caixa.getCategoriaCaixa().getId());
			stmt.setInt(2, caixa.getVenda().getId());
			stmt.setInt(3, caixa.getCompra().getId());
			stmt.setString(4, caixa.getTipo().getTipoCaixa());
			stmt.setString(5, caixa.getStatus().getStatusCaixa());
			stmt.setBigDecimal(6, caixa.getValor());
			stmt.setDate(7, caixa.getData());
	
			stmt.executeUpdate();
		}

	}

	public List<Caixa> listarCaixas() throws SQLException {

		List<Caixa> caixas = new ArrayList<>();

		String dql = "select * from vw_caixa";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {
	
			while(rset.next()) {
	
				Compra compra = null;
				Integer idCompra = rset.getInt("id_compra");
				if (idCompra != -1) {
					compra = new Compra(
							idCompra,
							rset.getDate("data_compra"),
							rset.getBigDecimal("valor_compra")
							);					
				}
				
				Venda venda = null;
				Integer idVenda = rset.getInt("id_venda");
				if (idVenda != -1) {
					venda = new Venda(
							idVenda,
							rset.getDate("data_venda"),
							rset.getBigDecimal("valor_venda"),
							StatusVenda.valueOf(rset.getString("status_venda"))
							);
				}
	
				CategoriaCaixa categoriaCaixa = new CategoriaCaixa(
						rset.getInt("id_categoriacaixa"),
						rset.getString("nome_categoriacaixa")
						);
	
				Caixa caixa = new Caixa(
						rset.getInt("id_caixa"),
						categoriaCaixa,
						compra,
						venda,
						TipoCaixa.valueOf(rset.getString("tipo_caixa")),
						StatusCaixa.valueOf(rset.getString("status_caixa")),
						rset.getBigDecimal("valor_caixa"),
						rset.getDate("data_caixa")
						);
	
				caixas.add(caixa);
	
			}
		}

		return caixas;

	}
	
	public Caixa buscarCaixaPorId(Integer id) throws SQLException {
		
		Caixa caixa = null;
		
		String dql = "select * from vw_caixa where id_caixa = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, id);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Compra compra = null;
					Integer idCompra = rset.getInt("id_compra");
					if (idCompra != -1) {
						compra = new Compra(
								idCompra,
								rset.getDate("data_compra"),
								rset.getBigDecimal("valor_compra")
								);					
					}
					
					Venda venda = null;
					Integer idVenda = rset.getInt("id_venda");
					if (idVenda != -1) {
						venda = new Venda(
								idVenda,
								rset.getDate("data_venda"),
								rset.getBigDecimal("valor_venda"),
								StatusVenda.valueOf(rset.getString("status_venda"))
								);
					}
		
					CategoriaCaixa categoriaCaixa = new CategoriaCaixa(
							rset.getInt("id_categoriacaixa"),
							rset.getString("nome_categoriacaixa")
							);
		
					caixa = new Caixa(
							rset.getInt("id_caixa"),
							categoriaCaixa,
							compra,
							venda,
							TipoCaixa.valueOf(rset.getString("tipo_caixa")),
							StatusCaixa.valueOf(rset.getString("status_caixa")),
							rset.getBigDecimal("valor_caixa"),
							rset.getDate("data_caixa")
							);
					
				}
				
			}
			
		}
		
		return caixa;
		
	}

	public void atualizarCaixa(Caixa caixa) throws SQLException {

		String dml = "update caixa set categoria_caixa = ?, venda = ?, compra = ?, tipo_caixa = ?, status_caixa = ?, valor_caixa = ?, data_caixa = ? where id_caixa = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
			
			stmt.setInt(1, caixa.getCategoriaCaixa().getId());
			stmt.setInt(2, caixa.getVenda().getId());
			stmt.setInt(3, caixa.getCompra().getId());
			stmt.setString(4, caixa.getTipo().getTipoCaixa());
			stmt.setString(5, caixa.getStatus().getStatusCaixa());
			stmt.setBigDecimal(6, caixa.getValor());
			stmt.setDate(7, caixa.getData());
			stmt.setInt(8, caixa.getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirCaixa(Integer id) throws SQLException {

		String dml = "update caixa set status_caixa = 'CANCELADO' where id_caixa = ?;";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, id);
	
			stmt.executeUpdate();

		}

	}

}
