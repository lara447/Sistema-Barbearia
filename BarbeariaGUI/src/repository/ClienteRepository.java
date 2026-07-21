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

import model.Cliente;

/**
 *
 * @author chris
 */
public class ClienteRepository {

	private static final String ARQUIVO_CLIENTES = "dados/clientes.csv";

	public static void salvarClientes(ArrayList<Cliente> listaClientes) {

		try {

			// BUFFEREDWRITER - melhora a escrita.
			// FILEWRITER - cria/escreve no arquivo

			BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_CLIENTES));

			for (Cliente c : listaClientes) {

				bw.write(c.getNome() + ";" + c.getTelefone() + ";" + c.getIdade() + ";" + c.getEstiloPreferido());

				bw.newLine();

			}

			bw.close();

		} catch (Exception e) {
			System.out.println("Erro ao salvar clientes!");
		}

	}

	public static ArrayList<Cliente> carregarClientes() {

		ArrayList<Cliente> listaClientes = new ArrayList<>();

		try {
			BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_CLIENTES));

			String linha;

			while ((linha = br.readLine()) != null) {

				String[] partes = linha.split(";");

				String nome = partes[0];
				String telefone = partes[1];
				int idade = Integer.parseInt(partes[2]);
				String estilo = partes[3];

				Cliente cliente = new Cliente(nome, telefone, idade, estilo);

				listaClientes.add(cliente);

			}

			br.close();

		} catch (Exception e) {
			System.out.println("Arquivo clientes não existe!");
		}

		return listaClientes;
	}

}
