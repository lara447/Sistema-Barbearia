/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author chris
 */
public class Servico {

	private String nome;
	private double valor;
	private int duracao;

	// construtor

	public Servico() {
		super();
	}

	
	public Servico(String nome, double valor, int duracao) {
		super();
		this.nome = nome;
		this.valor = valor;
		this.duracao = duracao;
	}

	
	// getts

	public String getNome() {
		return nome;
	}

	public int getDuracao() {
		return duracao;
	}

	public double getValor() {
		return valor;
	}

	// setts

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}
	
	//não é polimorfia
	public void exibirDados() {

		System.out.println("\nSERVIÇO");
		System.out.println("Nome: " + nome);
		System.out.println("Valor: R$ " + valor);
		System.out.println("Duração: " + duracao +" minutos");
		System.out.println("");


	}

}
