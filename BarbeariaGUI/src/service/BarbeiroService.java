/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.util.ArrayList;

import model.Barbeiro;
import util.Entrada;
import util.Validacao;
/**
 *
 * @author chris
 */
public class BarbeiroService {

	// METODOS MENU BARBEIROS ----

		public static void cadastrarBarbeiro(ArrayList<Barbeiro> listaBarbeiros) {

			System.out.println("\nCADASTRAR BARBEIRO: ");

			
			String nome = Entrada.lerString("Nome: ");
			
			
			String telefone = Entrada.lerString("Telefone: ");
			

			int idade = Validacao.lerIdadeValida("Idade: ");

			String especialidade = Entrada.lerString("Especialidade: ");

			Barbeiro novoBarbeiro = new Barbeiro(nome, telefone, idade, especialidade);
			listaBarbeiros.add(novoBarbeiro);
			System.out.println("Barbeiro cadastrado com sucesso!");

		}
		
		//LISTAR BARBEIROS
		public static void listarBarbeiros(ArrayList<Barbeiro> listaBarbeiros) {
			
			System.out.println("\nLISTA DE BARBEIROS");

			if (listaBarbeiros.isEmpty()) {
				System.out.println("Nenhum barbeiro cadastrado.");
				return;
			}

			for (Barbeiro b : listaBarbeiros) {
				b.exibirDados();
			}

		}
		//REMOVER BARNEIRO
		public static void removerBarbeiro(ArrayList<Barbeiro> listaBarbeiros) {

			System.out.println("\nREMOVER BARBEIRO");
			
			if (listaBarbeiros.isEmpty()) {
				System.out.println("Nenhum barbeiro cadastrado. ");
				return;
			}

			listarNomesBarbeiros(listaBarbeiros);

			System.out.println("-1 - Cancelar");

			int indice = Validacao.lerIndiceValido(listaBarbeiros.size(), "Digite o indice do barbeiro", true);
			if (indice == -1) {
				return;
			}

			Barbeiro removido = listaBarbeiros.remove(indice);
			System.out.println("Barbeiro removido: " + removido.getNome());

		}
		//EDITAR BARBEIRO
		
		public static void editarBarbeiro(ArrayList<Barbeiro> listaBarbeiros) {

			System.out.println("\nEDITAR BARBEIRO");
			if (listaBarbeiros.isEmpty()) {
				System.out.println("Nenhum Barbeiro cadastrado");
				return;
			}

			listarNomesBarbeiros(listaBarbeiros);
			System.out.println("-1 - Cancelar");
			int indice = Validacao.lerIndiceValido(listaBarbeiros.size(), "Digite o índice do barbeiro: ", true);

			if (indice == -1) {
				return;
			}

			Barbeiro barbeiro = listaBarbeiros.get(indice);
			System.out.println("Barbeiro selecionado: ");
			barbeiro.exibirDados();

			String novoNome = Entrada.lerString("Novo nome: ");

			String novoTelefone = Entrada.lerString("Novo telefone: ");

			int novaIdade = Validacao.lerIdadeValida("Nova idade: ");

			String novaEspecialidade = Entrada.lerString("Nova especialidade: ");

			barbeiro.setNome(novoNome);
			barbeiro.setTelefone(novoTelefone);
			barbeiro.setIdade(novaIdade);
			barbeiro.setEspecialidade(novaEspecialidade);

			System.out.println("Barbeiro atualizado com sucesso! ");

		}
		
		public static void listarNomesBarbeiros(ArrayList<Barbeiro> listaBarbeiros) {
			for (int i = 0; i < listaBarbeiros.size(); i++) {
				System.out.println(i + " - " + listaBarbeiros.get(i).getNome());
			}
		}
	
}
