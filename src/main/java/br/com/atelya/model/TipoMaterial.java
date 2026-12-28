package br.com.atelya.model;

public class TipoMaterial {

	private Integer id;
	private String nome;

	public TipoMaterial() {}

	public TipoMaterial(Integer id, String nome) {
		this.id = id;
		this.nome = nome;
	}

	public TipoMaterial(String nome) {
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
