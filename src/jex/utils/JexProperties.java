package jex.utils;

import java.util.Properties;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import jex.utils.JexLog;

public final class JexProperties {

	public static boolean definirPropriedade(Properties propriedades, String chave, String valor) {
		propriedades.setProperty(chave, valor);
		return true;
	}

	public static String obterPropriedade(Properties propriedades, String chave, String padrao) {
		if (propriedades.getProperty(chave) == null) {
			return padrao;
		} else {
			return propriedades.getProperty(chave);
		}
	}

	public static boolean carregarPropriedades(File arquivo, Properties propriedades) {
		if (!arquivo.exists() || !arquivo.isFile()) {
			return false;
		}
	
		try (FileInputStream fis = new FileInputStream(arquivo)) {
			propriedades.load(fis);
			return true;
		} catch (IOException e) {
			return false;
		}
	}

	public static boolean salvarPropriedades(File arquivo, Properties propriedades, String comentario) {
		File pastaPai = arquivo.getParentFile();
		
		try (FileOutputStream fos = new FileOutputStream(arquivo)) {
			if (pastaPai != null && !pastaPai.exists()) {
				pastaPai.mkdirs();
			}
		
			propriedades.store(fos, comentario);
			return true;
		} catch (IOException e) {
			return false;
		}
	}
}
