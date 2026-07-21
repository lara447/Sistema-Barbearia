/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.util.ArrayList;

import model.Servico;
import util.Entrada;
import util.Validacao;
/**
 *
 * @author chris
 */
public class ServicoService {

	// METODOS MENU SERVICOS ----
	
	
		//CADASTRAR SERVIÇO
		public static void cadastrarServico(ArrayList<Servico> listaServicos) {

			System.out.println("\nCADASTRAR SERVIÇO");

			String nome = Entrada.lerString("Nome do serviço: ");

			double valor = Entrada.lerInt("Valor: R$ ");
						

			int duracao = Entrada.lerInt("Duração (minutos): ");


			Servico novoServico = new Servico(nome, valor, duracao);
			listaServicos.add(novoServico);
			System.out.println("Serviço cadastrado com sucesso!");
		}

		// LISTAR SERVICOS DETALHADO
		public static void listarServico(ArrayList<Servico> listaServicos) {

			System.out.println("LISTA DE SERVIÇOS");
			if (listaServicos.isEmpty()) {
				System.out.println("Nenhum Serviço cadastrado!");
				return;
			}

			for (Servico s : listaServicos) {
				s.exibirDados();
			}

		}
		
		
		//REMOVER SERVIÇOS
		
		public static void removerServico(ArrayList<Servico> listaServicos) {

			System.out.println("\nREMOVER SERVICO");
			System.out.println();

			if (listaServicos.isEmpty()) {
				System.out.println("Nenhum serviço cadastrado.");
				return;
			}

			listarNomesServicos(listaServicos);

			System.out.println("-1 - Cancelar");

			int indice = Validacao.lerIndiceValido(listaServicos.size(), "Digite o índice do serviço", true);
			if (indice == -1) {
				return;
			}

			Servico removido = listaServicos.remove(indice);
			System.out.println("Serviço removido: " + removido.getNome());

		}
		
		//EDITAR SERVICO
		public static void editarServico(ArrayList<Servico> listaServicos) {
			System.out.println("\nEDITAR SERVIÇO");
			
			if (listaServicos.isEmpty()) {
				System.out.println("Nenhum serviço cadastrado.");
				return;
			}
			

			listarNomesServicos(listaServicos);
			System.out.println("-1 - Cancelar");
			
	
			int indice = Validacao.lerIndiceValido(listaServicos.size(), "Informe o indice do serviço: ", true);
			if (indice == -1) {
				return;
			}
			
			Servico servico = listaServicos.get(indice);
			
			System.out.println("Serviço selecionado: ");
			servico.exibirDados();

			String novoNome = Entrada.lerString("Novo nome do serviço: ");

			double novoValor = Entrada.lerDouble("Novo valor: R$ ");

			int novaDuracao = Entrada.lerInt("Nova duração(minutos)");


			servico.setNome(novoNome);
			servico.setValor(novoValor);
			servico.setDuracao(novaDuracao);

			System.out.println("Serviço atualizado com sucesso!");

		}
		
		// LISTAR APENAS OS NOMES DOS SERVIÇOS
		public static void listarNomesServicos(ArrayList<Servico> listaServicos) {
			for (int i = 0; i < listaServicos.size(); i++) {
				System.out.println(i + " - " + listaServicos.get(i).getNome());
			}
		}
}
