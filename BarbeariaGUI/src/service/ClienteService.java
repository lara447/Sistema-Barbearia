/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.util.ArrayList;

import model.Cliente;
import util.Entrada;
import util.Validacao;
/**
 *
 * @author chris
 */
public class ClienteService {
	
	
		//CADASTRAR CLIENTE
	
		public static void cadastrarCliente(ArrayList<Cliente> listaClientes) {

			System.out.println("\nCADASTRAR CLIENTE");

			
			String nome = Entrada.lerString("Nome: ");
			String telefone = Entrada.lerString("Telefone: ");

			int idade = Validacao.lerIdadeValida("Idade: ");

			String estilo = Entrada.lerString("Estilo Preferido: ");

			Cliente novoCliente = new Cliente(nome, telefone, idade, estilo);
			listaClientes.add(novoCliente);

			System.out.println("Cliente cadastrado com sucesso!");

		}
		
		//LISTAR CLIENTE
		
		public static void listarCliente(ArrayList<Cliente> listaClientes) {
			System.out.println("\nLISTA DE CLIENTES\n");

			if (listaClientes.isEmpty()) {
				System.out.println("Nenhum cliente cadastrado.");
				return;
			}
			for (Cliente c : listaClientes) {
				c.exibirDados();
			}

		}
		
		
		// REMOVER CLIENTE
		
		public static void removerCliente(ArrayList<Cliente> listaClientes) {

			System.out.println("\nREMOVER CLIENTE");

			// vericar se lista esta vazia
			if (listaClientes.isEmpty()) {
				System.out.println("Nenhum cliente cadastrado.");
				return;
			}

			listarNomesClientes(listaClientes);

			System.out.println("-1 - Cancelar");

			
			int indice = Validacao.lerIndiceValido(listaClientes.size(), "Digite o índice do cliente: ", true);
			if (indice == -1) {
				return;
			}

			Cliente removido = listaClientes.remove(indice);
			System.out.println("Cliente removido: " + removido.getNome());

		}
		
		
		//EDITAR CLIENTE 
		
		public static void editarCliente(ArrayList<Cliente> listaClientes) {

			System.out.println("\nEDITAR CLIENTE");
			
			if (listaClientes.isEmpty()) {
				System.out.println("Nenhum cliente cadastrado");
				return;
			}

			listarNomesClientes(listaClientes);
			System.out.println("-1 - Cancelar");

			int indice = Validacao.lerIndiceValido(listaClientes.size(), "Digite o índice do cliente: ", true);

			if (indice == -1) {
				return;
			}

			Cliente cliente = listaClientes.get(indice);

			System.out.println("\nCliente selecionado: ");
			cliente.exibirDados();

	
			String novoNome = Entrada.lerString("Novo nome: ");

			String novoTelefone = Entrada.lerString("Novo telefone: ");

			int novaIdade = Validacao.lerIdadeValida("Nova idade: ");

			String novoEstilo = Entrada.lerString("Novo estilo preferido: ");

			cliente.setNome(novoNome);
			cliente.setTelefone(novoTelefone);
			cliente.setIdade(novaIdade);
			cliente.setEstiloPreferido(novoEstilo);

			System.out.println("\nCliente editado com sucesso! ");

		}
		
		
		// LISTAR CLIENTES
		
		public static void listarNomesClientes(ArrayList<Cliente> listaClientes) {

			for (int i = 0; i < listaClientes.size(); i++) {
				System.out.println(i + " - " + listaClientes.get(i).getNome());
			}

		}
}
