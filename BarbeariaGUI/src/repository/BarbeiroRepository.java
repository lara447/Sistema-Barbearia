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

import model.Barbeiro;
/**
 *
 * @author chris
 */
public class BarbeiroRepository {

	private static final String ARQUIVO_BARBEIROS = "dados/barbeiros.csv";

	public static void salvarBarbeiros(ArrayList<Barbeiro> listaBarbeiros) {

		try {

			BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_BARBEIROS));

			for (Barbeiro b : listaBarbeiros) {
				
				bw.write(b.getNome() + ";" + b.getTelefone() + ";" + b.getIdade() + ";" + b.getEspecialidade());

				bw.newLine();
			}

			bw.close();

		} catch (Exception e) {
			System.out.println("Erro ao salvar barbeiros!");
		}

	}

	public static ArrayList<Barbeiro> carregarBarbeiros() {

		ArrayList<Barbeiro> listaBarbeiros = new ArrayList<>();

		try {

			BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_BARBEIROS));
			String linha;

			while ((linha = br.readLine()) != null) {

				String[] partes = linha.split(";");

				String nome = partes[0];
				String telefone = partes[1];
				int idade = Integer.parseInt(partes[2]);
				String especialidade = partes[3];

				Barbeiro barbeiro = new Barbeiro(nome, telefone, idade, especialidade);

				listaBarbeiros.add(barbeiro);

			}

			br.close();

		} catch (Exception e) {
			System.out.println("Arquivo barbeiros não existe!");
		}

		return listaBarbeiros;

	}

}

