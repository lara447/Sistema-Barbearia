/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author chris
 */
public abstract class Pessoa {

	private String nome;
	private String telefone;
	private int idade;

	// Contrutores
	public Pessoa() {
		super();
	}

	public Pessoa(String nome, String telefone, int idade) {
		super();
		this.nome = nome;
		this.telefone = telefone;
		this.idade = idade;
	}

	// Getts

	public String getNome() {
		return nome;
	}

	public String getTelefone() {
		return telefone;
	}

	public int getIdade() {
		return idade;
	}

	// Setts

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	// Metodo POLIMORFIA

	public abstract void exibirDados();

}
