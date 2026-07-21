/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author chris
 */
public class Cliente extends Pessoa {

	private String estiloPreferido;

	// Contrutores
	public Cliente() {
		super();

	}

	public Cliente(String nome, String telefone, int idade, String estiloPreferido) {
		super(nome, telefone, idade);

		this.estiloPreferido = estiloPreferido;
	}

	// Gett e Sett

	public String getEstiloPreferido() {
		return estiloPreferido;
	}

	public void setEstiloPreferido(String estiloPreferido) {
		this.estiloPreferido = estiloPreferido;
	}

	@Override
	public void exibirDados() {

		//System.out.println("CLIENTE");
		System.out.println("Nome: " + getNome());
		System.out.println("Telefone: " + getTelefone());
		System.out.println("Idade: " + getIdade());
		System.out.println("Estilo Preferido: " + getEstiloPreferido());
		System.out.println("");

	}

}

