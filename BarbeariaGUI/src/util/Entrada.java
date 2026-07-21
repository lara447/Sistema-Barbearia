/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.util.Scanner;
/**
 *
 * @author chris
 */
public class Entrada {

	private static Scanner teclado = new Scanner(System.in);
	
	
	// METODO PARA LER UMA VARIAVEL TIPO STRING
	public static String lerString(String mensagem) {
		
		
		System.out.println(mensagem);
		return teclado.nextLine();
	}
	
	public static int lerInt(String mensagem) {

		while (true) {

			try {

				System.out.println(mensagem);
				int valor = teclado.nextInt();
				teclado.nextLine();

				return valor;

			} catch (Exception e) {

				System.out.println("Digite um número válido!");
				teclado.nextLine();
			}
		}
	
		
	}
	
	// METODO PARA LER UMA VARIAVEL TIPO DOUBLE
	public static double lerDouble(String mensagem) {

		while (true) {

			try {

				System.out.println(mensagem);
				double valor = teclado.nextDouble();
				teclado.nextLine();

				return valor;

			} catch (Exception e) {

				System.out.println("Digite um valor válido!");
				teclado.nextLine();
			}
		}
	}
	
	
	public static void fecharScanner() {
		teclado.close();
	}
}
