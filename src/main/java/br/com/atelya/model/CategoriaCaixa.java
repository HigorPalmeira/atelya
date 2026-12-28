package br.com.atelya.model;

public class CategoriaCaixa {

	private Integer id;
	private String nome;

	public CategoriaCaixa() {}

	public CategoriaCaixa(Integer id, String nome) {
		this.id = id;
		this.nome = nome;
	}

	public CategoriaCaixa(String nome) {
		this.nome = nome;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
