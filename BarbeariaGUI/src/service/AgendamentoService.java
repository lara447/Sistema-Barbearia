/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.util.ArrayList;

import model.Agendamento;
import model.Barbeiro;
import model.Cliente;
import model.Servico;
import util.Entrada;
import util.Validacao;
/**
 *
 * @author chris
 */
public class AgendamentoService {
	
	// METODOS MENU AGENDAMENTO ----
		public static void cadastrarAgendamento(ArrayList<Agendamento> listaAgendamentos, ArrayList<Cliente> listaClientes,
				ArrayList<Barbeiro> listaBarbeiros, ArrayList<Servico> listaServicos) {

			System.out.println("\nCADASTRAR AGENDAMENTO");

			// validação das listas

			if (listaClientes.isEmpty()) {
				System.out.println("Nenhum cliente cadastrado.");
				return;
			}
			if (listaBarbeiros.isEmpty()) {
				System.out.println("Nenhum barbeiro cadastrado.");
				return;
			}
			if (listaServicos.isEmpty()) {
				System.out.println("Nenhum serviço cadastrado.");
				return;
			}
			
			

			String data = Entrada.lerString("Data: ");

			String horario = Entrada.lerString("Horário: ");
			
			
			// CLIENTES
			System.out.println("\nCLIENTES: ");
			
			ClienteService.listarNomesClientes(listaClientes);
			
			int indiceCliente = Validacao.lerIndiceValido(listaClientes.size(), "Escolha o cliente: ", true);
			if (indiceCliente == -1) {
				return;
			}
			Cliente clienteEscolhido = listaClientes.get(indiceCliente);

			// BARBEIRO
			
			System.out.println("\nBARBEIROS: ");
			BarbeiroService.listarNomesBarbeiros(listaBarbeiros);
			
			int indiceBarbeiro = Validacao.lerIndiceValido(listaBarbeiros.size(), "Escolha o barbeiro", true);
			if (indiceBarbeiro == -1) {
				return;
			}
			Barbeiro barbeiroEscolhido = listaBarbeiros.get(indiceBarbeiro);
			
			
			//SERVICO
			
			System.out.println("\nSERVIÇOS: ");
			ServicoService.listarNomesServicos(listaServicos);
			
			int indiceServico = Validacao.lerIndiceValido(listaServicos.size(), "Escolha o serviço: ", true);
			if (indiceServico == -1) {
				return;
			}
			Servico servicoEscolhido = listaServicos.get(indiceServico);

			Agendamento novoAgendamento = new Agendamento(data, horario, clienteEscolhido, barbeiroEscolhido,
					servicoEscolhido);
			listaAgendamentos.add(novoAgendamento);

			System.out.println("Agendamento feito com sucesso! ");

		}
		
		
		// LISTAR AGENDAMENTOS
		
		public static void listarAgendamentos(ArrayList<Agendamento> listaAgendamentos) {
			
			System.out.println("AGENDAMENTOS\n");
			
			if (listaAgendamentos.isEmpty()) {
				System.out.println("Nenhum agendamento cadastrado");
				return;
			}
			
			for (Agendamento a : listaAgendamentos) {
				a.exibirAgendamento();
			}
		}
		
		//REMOVER AGENDAMENTO
		
		public static void removerAgendamentos(ArrayList<Agendamento> listaAgendamentos) {
			
			System.out.println("REMOVER AGENDAMENTOS\n");

			if (listaAgendamentos.isEmpty()) {
				System.out.println("Nenhum agendamento cadastrado");
				return;
			}

			listarAgendamentosResumido(listaAgendamentos);
			System.out.println("-1 - Cancelar");

			int indice = Validacao.lerIndiceValido(listaAgendamentos.size(), " Digite o índice do agendamento: ", true);
			if (indice == -1) {
				return;
			}
			
			Agendamento removido = listaAgendamentos.remove(indice);
			System.out.println("\nAgendamento removido com sucesso!");
			System.out.println(removido.getCliente().getNome() + " | " + removido.getData() + " " + removido.getHorario());
		}
		
		//EDITAR AGENDAMENTO
		
		public static void editarAgendamento(ArrayList<Agendamento> listaAgendamentos,
				ArrayList<Barbeiro> listaBarbeiros) {

			System.out.println("\nEDITAR AGENDAMENTO: ");
			
			if (listaAgendamentos.isEmpty()) {
				System.out.println("Nenhum agendamento cadastrado");
				return;
			}

			listarAgendamentosResumido(listaAgendamentos);
			
			System.out.println("-1 - Cancelar");

			int indice = Validacao.lerIndiceValido(listaAgendamentos.size(), " Digite o índice do agendamento: ", true);
			if (indice == -1) {
				return;
			}

			Agendamento agendamento = listaAgendamentos.get(indice);

			
			String novaData = Entrada.lerString("Informe a nova data: ");
			
			String novaHorario = Entrada.lerString("Informe o novo horario: ");

			System.out.println("\nBARBEIROS:");
			
			BarbeiroService.listarNomesBarbeiros(listaBarbeiros);

			int indiceNovoBarbeiro = Validacao.lerIndiceValido(listaBarbeiros.size(), "Escolha o barbeiro: ", false);

			Barbeiro novoBarbeiro = listaBarbeiros.get(indiceNovoBarbeiro);

			agendamento.setData(novaData);
			agendamento.setHorario(novaHorario);
			agendamento.setBarbeiro(novoBarbeiro);

			System.out.println("Agendamento editado com sucesso! ");

		}
		
		//LISTAR AGENDAMENTOS RESUMIDOS
		
		public static void listarAgendamentosResumido(ArrayList<Agendamento> listaAgendamentos) {

			for (int i = 0; i < listaAgendamentos.size(); i++) {
				Agendamento a = listaAgendamentos.get(i);

				System.out.println(i + " - " + a.getCliente().getNome() + " | " + a.getBarbeiro().getNome() + " | "
						+ a.getServico().getNome() + " | " + a.getData() + " " + a.getHorario());
			}

		}
}

