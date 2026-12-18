package jex.utils;

import jex.utils.*;

import java.util.Properties;
import java.io.File;

public class JexUtils {

	private static String nomeDaAplicacao;
	private static String horaDeInicio = new JexTime().getHorarioAtual();
	private static Properties configs = new Properties();
	private static File arquivoConfig = new File("propriedades.properties");

	public static boolean setNome(String nome) {
		if (nome != null && !nome.trim().equals("")) {
			nomeDaAplicacao = nome;
			return true;
		} else {
			return false;
		}
	}

	public static String getNome() {
		return nomeDaAplicacao;
	}

	public static String getHoraDeInicio() {
		return horaDeInicio;
	}

	public static boolean salvarConfiguracoes() {
		JexProperties jexProperties = new JexProperties();
	
		if (nomeDaAplicacao != null) {
			jexProperties.definirPropriedade(configs, "nomeDaAplicacao", nomeDaAplicacao);
		}

		return jexProperties.salvarPropriedades(arquivoConfig, configs, "Configurações do projeto");
	}

	public static boolean carregarConfiguracoes() {
		JexProperties jexProperties = new JexProperties();
	
		jexProperties.carregarPropriedades(arquivoConfig, configs);
		jexProperties.obterPropriedade(configs, "nomeDaAplicacao", "indefinido");

		return true;
	}
}
