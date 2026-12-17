package jex.utils.log;

import java.util.List;
import java.util.ArrayList;

public final class JexLog {

	// Variáveis
	public static String corNegrito = "\u001B[1m";
	public static String corSublinhado = "\u001B[4m";
	public static String resetarCor = "\u001B[0m";
	
	public static String corPreto = "\u001B[90m";
	public static String corVermelho = "\u001B[91m";
	public static String corVerde = "\u001B[92m";
	public static String corAmarelo = "\u001B[93m";
	public static String corAzul = "\u001B[94m";
	public static String corRoxo = "\u001B[95m";
	public static String corCiano = "\u001B[96m";
	public static String corBranco = "\u001B[97m";
	
	public static String fundoVermelho = "\u001B[41m";
	public static String fundoVerde = "\u001B[42m";
	public static String fundoAmarelo = "\u001B[43m";
	public static String fundoAzul = "\u001B[44m";
	public static String fundoVermelhoBrilhante = "\u001B[101m";
	public static String fundoAmareloBrilhante = "\u001B[103m";

	// Imprime e depois desse para a próxima linha
	public static void imprimir(Object mensagem) {
		System.out.println(mensagem);
	}

	// Padrão: Imprime apenas na mesma linha
	public static void imprimirML(Object mensagem) {
		System.out.print(mensagem);
	}

	// Simbolos: ╚╔╗╝║═
	// Método que imprime um título na tela
	public static void imprimirT(Object titulo, byte estilo) {
		if (estilo == 1) {
			System.out.println("===== " + titulo + " =====");
		} else if (estilo == 2) {
			String tituloConvertido = String.valueOf(titulo);
			List<Character> caracteres = new ArrayList<> ();

			for (int i = 0; i < tituloConvertido.length(); i++) {
				caracteres.add(tituloConvertido.charAt(i));
			}
		
			imprimirML("╔═════");

			for (int i = 0; i < caracteres.size(); i++) {
				imprimirML("═");
			}

			imprimir("═════╗");

			imprimir("║     " + titulo + "     ║");

			imprimirML("╚═════");

			for (int i = 0; i < caracteres.size(); i++) {
				imprimirML("═");
			}

			imprimir("═════╝");
		}
	}

	public static void erro(Object mensagem) {
		System.out.print(corVermelho);
		System.out.print(mensagem);
		System.out.println(resetarCor);
	}

	public static void sucesso(Object mensagem) {
		System.out.print(corVerde);
		System.out.print(mensagem);
		System.out.println(resetarCor);
	}

	public static void aviso(Object mensagem) {
		System.out.print(corAmarelo);
		System.out.print(mensagem);
		System.out.println(resetarCor);
	}

	public static void destaque(Object mensagem) {
		System.out.print(corNegrito);
		System.out.print(mensagem);
		System.out.println(resetarCor);
	}

	// Método personalizado com as cores e coisas do usuário
	public static void personalizado(List<String> personalizacoes, Object mensagem) {
		for (int i = 0; i < personalizacoes.size(); i++) {
			System.out.print(personalizacoes.get(i));
		}

		System.out.print(mensagem);
		System.out.println(resetarCor);
	}

	// Métodos que exibem uma mensagem com uma cor só que na mesma linha
	public static void erroML(Object mensagem) {
		System.out.print(corVermelho);
		System.out.print(mensagem);
		System.out.print(resetarCor);
	}

	public static void sucessoML(Object mensagem) {
		System.out.print(corVerde);
		System.out.print(mensagem);
		System.out.print(resetarCor);
	}

	public static void avisoML(Object mensagem) {
		System.out.print(corAmarelo);
		System.out.print(mensagem);
		System.out.print(resetarCor);
	}

	public static void destaqueML(Object mensagem) {
		System.out.print(corNegrito);
		System.out.print(mensagem);
		System.out.print(resetarCor);
	}

	// Método personalizado com as cores e coisas do usuário
	public static void personalizadoML(List<String> personalizacoes, Object mensagem) {
		for (int i = 0; i < personalizacoes.size(); i++) {
			System.out.print(personalizacoes.get(i));
		}

		System.out.print(mensagem);
		System.out.print(resetarCor);
	}

	// Método que muda a cor
	public static void mudarCor(String cor) {
		System.out.print(cor);
	}

	// Método que reseta a cor
	public static void resetarCor() {
		System.out.print(resetarCor);
	}
}

