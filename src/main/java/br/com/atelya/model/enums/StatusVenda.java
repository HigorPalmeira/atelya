package br.com.atelya.model.enums;

public enum StatusVenda {
	
	PENDENTE("PENDENTE"),
	FINALIZADA("FINALIZADA"),
	CANCELADA("CANCELADA");
	
	private String descricao;
	
	StatusVenda(String descricao) {
		this.descricao = descricao;
	}
	
	public String getStatusVenda() {
		return this.descricao;
	}

}
