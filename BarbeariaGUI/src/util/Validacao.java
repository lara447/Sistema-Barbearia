/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author chris
 */
public class Validacao {
	
	public static int lerIdadeValida(String mensagem) {
		int idade;

		while (true) {

			idade = Entrada.lerInt(mensagem);

			if (idade < 0) {
				System.out.println("Idade inválida");
				continue;
			}

			return idade;

		}

	}

	public static int lerIndiceValido(int tamanhoLista, String mensagem, boolean permitirCancelar) {

		int indice;

		while (true) {

			indice = Entrada.lerInt(mensagem);

			// para permitir cancelar os 2 precisam ser verdadeiros
			if (permitirCancelar && indice == -1) {
				System.out.println("Voltando");
				return -1;
			}

			if (indice < 0 || indice >= tamanhoLista) {
				System.out.println("Índice inválido.");
				continue;
			}

			return indice;
		}

	}

}

