package br.com.atelya.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.ItemVenda;
import br.com.atelya.model.Producao;
import br.com.atelya.model.Venda;
import br.com.atelya.model.enums.StatusProducao;
import br.com.atelya.model.enums.StatusVenda;

public class ItemVendaDAO {

	private Connection connection;

	public ItemVendaDAO(Connection connection) {
		this.connection = connection;
	}

	public void addItemVenda(ItemVenda itemVenda) throws SQLException {

		String dml = "insert into item_venda (venda, producao, quantidade_itemvenda, valor_unitario_itemvenda) values (?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {

			stmt.setInt(1, itemVenda.getVenda().getId());
			stmt.setInt(2, itemVenda.getProducao().getId());
			stmt.setInt(3, itemVenda.getQuantidade());
			stmt.setBigDecimal(4, itemVenda.getValorUnitario());
	
			stmt.executeUpdate();

		}

	}

	public List<ItemVenda> listarItensVenda() throws SQLException {

		List<ItemVenda> itensVenda = new ArrayList<>();

		String dql = "select * from vw_itemvenda";

		try (PreparedStatement stmt = connection.prepareStatement(dql);
				ResultSet rset = stmt.executeQuery();) {

			while(rset.next()) {
	
				Producao producao = new Producao(
						rset.getInt("id_producao_itemvenda"),
						rset.getInt("tempo_gasto_producao_itemvenda"),
						rset.getBigDecimal("peso_final_producao_itemvenda"),
						rset.getDate("data_producao_itemvenda"),
						StatusProducao.valueOf(rset.getString("status_producao_itemvenda")),
						rset.getString("tamanho_producao_itemvenda")
						);
	
				Venda venda = new Venda(
						rset.getInt("id_venda_itemvenda"),
						rset.getDate("data_venda_itemvenda"),
						rset.getBigDecimal("valor_venda_itemvenda"),
						StatusVenda.valueOf(rset.getString("status_venda_itemvenda"))
						);
	
				ItemVenda itemVenda = new ItemVenda(
						venda,
						producao,
						rset.getInt("quantidade_itemvenda"),
						rset.getBigDecimal("valor_unitario_itemvenda")
						);
	
				itensVenda.add(itemVenda);
	
			}

		}

		return itensVenda;

	}
	
	public ItemVenda buscarItemVendaPorProducaoEVenda(Integer idProducao, Integer idVenda) throws SQLException {
		
		ItemVenda itemVenda = null;
		
		String dql = "select * from vw_itemvenda where id_producao = ? and id_venda = ?";
		
		try (PreparedStatement stmt = connection.prepareStatement(dql)) {
			
			stmt.setInt(1, idProducao);
			stmt.setInt(2, idVenda);
			
			try (ResultSet rset = stmt.executeQuery()) {
				
				if (rset.next()) {
					
					Producao producao = new Producao(
							rset.getInt("id_producao_itemvenda"),
							rset.getInt("tempo_gasto_producao_itemvenda"),
							rset.getBigDecimal("peso_final_producao_itemvenda"),
							rset.getDate("data_producao_itemvenda"),
							StatusProducao.valueOf(rset.getString("status_producao_itemvenda")),
							rset.getString("tamanho_producao_itemvenda")
							);
		
					Venda venda = new Venda(
							rset.getInt("id_venda_itemvenda"),
							rset.getDate("data_venda_itemvenda"),
							rset.getBigDecimal("valor_venda_itemvenda"),
							StatusVenda.valueOf(rset.getString("status_venda_itemvenda"))
							);
		
					itemVenda = new ItemVenda(
							venda,
							producao,
							rset.getInt("quantidade_itemvenda"),
							rset.getBigDecimal("valor_unitario_itemvenda")
							);
					
				}
				
			}
		}
		
		return itemVenda;
		
	}

	public void atualizarItemVenda(ItemVenda itemVenda) throws SQLException {

		String dml = "update item_venda set quantidade_itemvenda = ?, valor_unitario_itemvenda = ? where venda = ? and producao = ?";

		try (PreparedStatement stmt = connection.prepareStatement(dml)) {
	
			stmt.setInt(1, itemVenda.getQuantidade());
			stmt.setBigDecimal(2, itemVenda.getValorUnitario());
			stmt.setInt(3, itemVenda.getVenda().getId());
			stmt.setInt(4, itemVenda.getProducao().getId());
	
			stmt.executeUpdate();

		}

	}

	public void excluirItemVenda(Venda venda, Producao producao) throws SQLException {

		String dml = "{call sp_excluir_itemvenda(?, ?)}";

		try (CallableStatement stmt = connection.prepareCall(dml)) {
	
			stmt.setInt(1, venda.getId());
			stmt.setInt(2, producao.getId());
	
			stmt.execute();

		}

	}

}
