/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author chris
 */
public class Barbeiro extends Pessoa {

	private String especialidade;

	// Construtores

	public Barbeiro() {
		super();

	}

	public Barbeiro(String nome, String telefone, int idade, String especialidade) {
		super(nome, telefone, idade);

		this.especialidade = especialidade;
	}

	// Gett e Sett

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}

	@Override
	public void exibirDados() {
		
		//System.out.println("BARBEIRO");
		System.out.println("Nome: " + getNome());
		System.out.println("Telefone: " + getTelefone());
		System.out.println("Idade: " + getIdade());
		System.out.println("Especialidade: " + getEspecialidade());
		System.out.println();

	}

}
