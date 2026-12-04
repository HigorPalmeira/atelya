package br.com.atelya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.atelya.model.Cliente;
import br.com.atelya.model.ItemVenda;
import br.com.atelya.model.Peca;
import br.com.atelya.model.Producao;
import br.com.atelya.model.Usuario;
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
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, itemVenda.getVenda().getId());
		stmt.setInt(2, itemVenda.getProducao().getId());
		stmt.setInt(3, itemVenda.getQuantidade());
		stmt.setBigDecimal(4, itemVenda.getValorUnitario());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public List<ItemVenda> listarItensVenda() throws SQLException {
		
		List<ItemVenda> itensVenda = new ArrayList<ItemVenda>();
		
		String dql = "select * from vw_select_itemvenda";
		
		PreparedStatement stmt = connection.prepareStatement(dql);
		ResultSet rset = stmt.executeQuery();
		
		while(rset.next()) {
			
			Usuario usuarioProducao = new Usuario(
					rset.getInt("id_usuario_producao_itemvenda"),
					rset.getString("nome_usuario_producao_itemvenda"),
					rset.getString("email_usuario_producao_itemvenda"),
					rset.getString("senha_usuario_producao_itemvenda"),
					rset.getString("papel_usuario_producao_itemvenda")
					);
			
			Peca pecaProducao = new Peca(
					rset.getInt("id_peca_producao_itemvenda"),
					rset.getString("nome_peca_producao_itemvenda"),
					rset.getString("descricao_peca_producao_itemvenda")
					);
			
			Producao producao = new Producao(
					rset.getInt("id_producao_itemvenda"),
					pecaProducao,
					usuarioProducao,
					rset.getInt("tempo_gasto_producao_itemvenda"),
					rset.getBigDecimal("peso_final_producao_itemvenda"),
					rset.getDate("data_producao_itemvenda"),
					StatusProducao.valueOf(rset.getString("status_producao_itemvenda")),
					rset.getString("tamanho_producao_itemvenda")
					);
			
			Usuario usuarioVenda = new Usuario(
					rset.getInt("id_usuario_venda_itemvenda"),
					rset.getString("nome_usuario_venda_itemvenda"),
					rset.getString("email_usuario_venda_itemvenda"),
					rset.getString("senha_usuario_venda_itemvenda"),
					rset.getString("papel_usuario_venda_itemvenda")
					);
			
			Cliente clienteVenda = new Cliente(
					rset.getInt("id_cliente_venda_itemvenda"),
					rset.getString("nome_cliente_venda_itemvenda"),
					rset.getString("telefone_cliente_venda_itemvenda")
					);
			
			Venda venda = new Venda(
					rset.getInt("id_venda_itemvenda"),
					clienteVenda,
					usuarioVenda,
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
		
		rset.close();
		stmt.close();
		
		return itensVenda;
		
	}
	
	public void atualizarItemVenda(ItemVenda itemVenda) throws SQLException {
		
		String dml = "update item_venda set quantidade_itemvenda = ?, valor_unitario_itemvenda = ? where venda = ? and producao = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, itemVenda.getQuantidade());
		stmt.setBigDecimal(2, itemVenda.getValorUnitario());
		stmt.setInt(3, itemVenda.getVenda().getId());
		stmt.setInt(4, itemVenda.getProducao().getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
	public void excluirItemVenda(Venda venda, Producao producao) throws SQLException {
		
		String dml = "delete from item_venda where venda = ? and producao = ?";
		
		PreparedStatement stmt = connection.prepareStatement(dml);
		
		stmt.setInt(1, venda.getId());
		stmt.setInt(2, producao.getId());
		
		stmt.executeUpdate();
		
		stmt.close();
		
	}
	
}
