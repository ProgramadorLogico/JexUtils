package jex.utils;

import jex.utils.log.JexLog;
import jex.utils.time.JexTime;
import jex.utils.properties.JexProperties;

import java.util.Properties;
import java.io.File;

public class JexUtils {

	private String nomeDaAplicacao;
	private String horaDeInicio = new JexTime().getHorarioAtual();
	private Properties configs = new Properties();
	private File arquivoConfig = new File("propriedades.properties");

	public boolean setNome(String nome) {
		if (nome != null && !nome.trim().equals("")) {
			this.nomeDaAplicacao = nome;
			return true;
		} else {
			return false;
		}
	}

	public String getNome() {
		return nomeDaAplicacao;
	}

	public String getHoraDeInicio() {
		return horaDeInicio;
	}

	public boolean salvarConfiguracoes() {
		JexProperties jexProperties = new JexProperties();
	
		if (nomeDaAplicacao != null) {
			jexProperties.definirPropriedade(configs, "nomeDaAplicacao", nomeDaAplicacao);
		}

		return jexProperties.salvarPropriedades(arquivoConfig, configs, "Configurações do projeto");
	}

	public boolean carregarConfiguracoes() {
		JexProperties jexProperties = new JexProperties();
	
		jexProperties.carregarPropriedades(arquivoConfig, configs);
		jexProperties.obterPropriedade(configs, "nomeDaAplicacao", "indefinido");

		return true;
	}
}
