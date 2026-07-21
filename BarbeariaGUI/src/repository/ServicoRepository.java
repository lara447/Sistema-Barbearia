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

import model.Servico;
/**
 *
 * @author chris
 */
public class ServicoRepository {

	private static final String ARQUIVO_SERVICOS = "dados/servicos.csv";

	public static void salvarServicos(ArrayList<Servico> listaServicos) {

		try {

			BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_SERVICOS));

			for (Servico s : listaServicos) {
				bw.write(s.getNome() + ";" + s.getValor() + ";" + s.getDuracao());
				bw.newLine();
			}

			bw.close();

		} catch (Exception e) {
			System.out.println("Erro ao salvar serviços!");
		}

	}

	public static ArrayList<Servico> carregarServicos() {

		ArrayList<Servico> listaServicos = new ArrayList<>();

		try {

			BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_SERVICOS));
			String linha;

			while ((linha = br.readLine()) != null) {
				
				String[] partes = linha.split(";");

				String nome = partes[0];
				double valor = Double.parseDouble(partes[1]);
				int duracao = Integer.parseInt(partes[2]);

				Servico servico = new Servico(nome, valor, duracao);

				listaServicos.add(servico);

			}
			br.close();

		} catch (Exception e) {
			System.out.println("Arquivo servicos não existe");

		}

		return listaServicos;
	}

}
