/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

import model.Agendamento;
import model.Barbeiro;
import model.Cliente;
import model.Servico;
/**
 *
 * @author chris
 */
public class AgendamentoRepository {

	private static final String ARQUIVO_AGENDAMENTOS = "dados/agendamentos.csv";

	public static void salvarAgendamentos(ArrayList<Agendamento> listaAgendamentos) {

		try {

			BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_AGENDAMENTOS));

			for (Agendamento a : listaAgendamentos) {

				bw.write(a.getData() + ";" + a.getHorario() + ";" + a.getCliente().getNome() + ";" 
						+ a.getBarbeiro().getNome() + ";"+ a.getServico().getNome()

				);

			}
			
			bw.close();
			
		} catch (Exception e) {
			System.out.println("Erro ao salvar agendamento!");
		}

	}

	public static ArrayList<Agendamento> carregarAgendamentos(ArrayList<Cliente> listaClientes,
			ArrayList<Barbeiro> listaBarbeiros, ArrayList<Servico> listaServicos) {

		ArrayList<Agendamento> listaAgendamentos = new ArrayList<Agendamento>();

		try {

			BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_AGENDAMENTOS));

			String linha;

			while ((linha = br.readLine()) != null) {

				String[] partes = linha.split(";");

				String data = partes[0];
				String horario = partes[1];

				String nomeCliente = partes[2];
				String nomeBarbeiro = partes[3];
				String nomeServico = partes[4];

				Cliente clienteEncontrado = null;
				Barbeiro barbeiroEncontrado = null;
				Servico servicoEncontrado = null;

				// procura o cliente
				for (Cliente c : listaClientes) {

					if (c.getNome().equals(nomeCliente)) {
						clienteEncontrado = c;
						break;
					}

				}

				// procurar babeiro
				for (Barbeiro b : listaBarbeiros) {

					if (b.getNome().equals(nomeBarbeiro)) {
						barbeiroEncontrado = b;
						break;
					}
				}

				// procurar o servico
				for (Servico s : listaServicos) {

					if (s.getNome().equals(nomeServico)) {
						servicoEncontrado = s;
						break;

					}

				}

				// cria apenas se encontrar tudo

				if (clienteEncontrado != null && barbeiroEncontrado != null && servicoEncontrado != null) {

					Agendamento agendamento = new Agendamento(data, horario, clienteEncontrado, barbeiroEncontrado,
							servicoEncontrado);

					listaAgendamentos.add(agendamento);

				}

			}

			br.close();

		} catch (Exception e) {
			System.out.println("Arquivo agendamento não existe!");
		}

		return listaAgendamentos;

	}

}
