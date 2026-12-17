package jex.utils.input;

import java.util.Scanner;

public final class JexInput {

	private static Scanner leitor = new Scanner(System.in);
	private static String entrada;

	public static String lerEntrada() {
		entrada = leitor.nextLine();
		return entrada;
	}
	
	public static String lerEntradaM(String mensagem) {
		System.out.print(mensagem);
	
		entrada = leitor.nextLine();
		return entrada;
	}
}

