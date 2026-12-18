package jex.utils;

import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.BufferedWriter;

import java.util.ArrayList;
import java.util.List;

public final class JexFile {

	private static String ultimoErro;

	public static boolean existe(File caminho) {
		if (caminho.exists()) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean criarArquivo(File arquivo) {
		try {
			arquivo.createNewFile();
			return true;
		} catch (IOException e) {
			ultimoErro = e.getMessage();
			return false;
		}
	}

	public static boolean criarPastaPai(File arquivo) {
		File pastaPai = arquivo.getParentFile();

		pastaPai.mkdirs();
		return true;
	}

	public static boolean eArquivo(File arquivo) {
		if (arquivo.isFile()) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean eDiretorio(File diretorio) {
		if (diretorio.isDirectory()) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean escreverLinha(File arquivo, String texto, boolean sobescrever) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo, !sobescrever))) {
			bw.write(texto);
			bw.newLine();

			return true;
		} catch (IOException e) {
			ultimoErro = e.getMessage();
			return false;
		} 
	}

	public static boolean lerArquivo(File arquivo, List<String> destino) {
		String linha;
	
		try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
			while ((linha = br.readLine()) != null) {
				destino.add(linha);
			}

			return true;
		} catch (IOException e) {
			ultimoErro = e.getMessage();
			return false;
		}
	}

	public static boolean escreverArquivo(File arquivo, List<String> aEscrever, boolean sobescrever) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo, !sobescrever))) {
			for (String linha : aEscrever) {
				if (linha == null) {
					bw.write("");
				} else {
					bw.write(linha);
				}

				bw.newLine();
			}

			return true;
		} catch (IOException e) {
			ultimoErro = e.getMessage();
			return false;
		}
	}

	public static boolean copiarArquivo(File origem, File destino) {
		try (
			FileInputStream entrada = new FileInputStream(origem);
			FileOutputStream saida = new FileOutputStream(destino)
		) {
			byte[] buffer = new byte[1024];
			int bytesLidos;

			while ((bytesLidos = entrada.read(buffer)) != -1) {
				saida.write(buffer, 0, bytesLidos);
			}

			return true;
		} catch (IOException e) {
			ultimoErro = e.getMessage();
			return false;
		}
	}

	public static boolean prepararArquivo(File arquivo) {
		if (arquivo == null) {
			ultimoErro = "Arquivo nulo";
			return false;
		}
	
		if (existe(arquivo)) {
			if (eDiretorio(arquivo)) {
				ultimoErro = "O caminho aponta para um diretorio";
				return false;
			}
			return true;
		}
	
		if (!criarPastaPai(arquivo)) {
			return false;
		}
	
		if (!criarArquivo(arquivo)) {
			return false;
		}
	
		return true;
	}

	public static String getErro() {
		return ultimoErro;
	}
}
