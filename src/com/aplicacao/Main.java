package com.aplicacao;

import jex.utils.JexUtils;
import jex.utils.input.JexInput;
import jex.utils.log.JexLog;
import jex.utils.properties.JexProperties;
import jex.utils.time.JexTime;
import jex.utils.wait.JexWait;

import java.io.File;
import java.util.List;
import java.util.Properties;

public final class Main {

	private static int totalDeErros = 0;

	public static void main(String[] args) {
		if (args.length == 0) {
			JexLog.erro("Nenhum parâmetro foi passado ao programa");
			totalDeErros++;
			JexLog.imprimir("Utilize o parâmetro 'ajuda' para listar as funções disponíveis");
			return;
		}

		String comandoInicial = args[0].toLowerCase().trim();

		switch (comandoInicial) {

			case "ajuda":
				listarOpcoes();
				break;

			case "testarutils":
				testarUtils();
				break;

			case "testarlog":
				testarLog();
				break;

			case "testarinput":
				testarInput();
				break;

			case "testarwait":
				testarWait();
				break;

			case "testartime":
				testarTime();
				break;

			case "testarproperties":
				testarProperties();
				break;

			case "tudo":
				testarUtils();
				JexLog.imprimir("");
				testarLog();
				JexLog.imprimir("");
				testarTime();
				JexLog.imprimir("");
				testarWait();
				JexLog.imprimir("");
				testarProperties();
				JexLog.imprimir("");
				testarInput();
				break;

			default:
				JexLog.erro("Comando desconhecido: " + args[0]);
				totalDeErros++;
				JexLog.aviso("Use o parâmetro 'ajuda' para ver os comandos válidos.");
				break;
		}

		if (totalDeErros > 0) {
			JexLog.aviso("Execução finalizada com " + totalDeErros + " erro(s).");
		}
	}

	private static void listarOpcoes() {
		JexLog.imprimirT("JexUtils - Comandos", (byte) 2);
		JexLog.imprimir("ajuda             - Lista todos os comandos disponíveis");
		JexLog.imprimir("testarutils       - Testa nome, hora de início e configs do JexUtils");
		JexLog.imprimir("testarlog         - Testa cores, títulos e estilos do JexLog");
		JexLog.imprimir("testarinput       - Testa leitura de dados com o JexInput");
		JexLog.imprimir("testarwait        - Testa a pausa de execução com o JexWait");
		JexLog.imprimir("testartime        - Testa data, hora e fuso com o JexTime");
		JexLog.imprimir("testarproperties  - Testa salvar e carregar arquivo com o JexProperties");
		JexLog.imprimir("tudo              - Executa todos os testes em sequência");
	}

	private static void testarUtils() {
		JexLog.imprimirT("Teste: JexUtils", (byte) 1);
		JexUtils jexUtils = new JexUtils();

		jexUtils.setNome("Aplicação");

		JexLog.imprimir("Nome: " + jexUtils.getNome());
		JexLog.imprimir("Hora de início: " + jexUtils.getHoraDeInicio());

		if (jexUtils.salvarConfiguracoes()) {
			JexLog.sucesso("Configurações salvas em propriedades.properties!");
		} else {
			JexLog.erro("Falha ao salvar configurações.");
			totalDeErros++;
		}

		if (jexUtils.carregarConfiguracoes()) {
			JexLog.sucesso("Configurações carregadas!");
		} else {
			JexLog.erro("Falha ao carregar configurações.");
			totalDeErros++;
		}
	}

	private static void testarLog() {
		JexLog.imprimirT("Teste: JexLog", (byte) 1);
		JexLog.imprimir("Olá Mundo");
		JexLog.imprimirML("Olá mundo ");
		JexLog.imprimir("Olá mundo");
		JexLog.imprimirT("Olá mundo", (byte) 1);
		JexLog.imprimirT("Olá mundo", (byte) 2);
		JexLog.erro("Olá mundo");
		JexLog.aviso("Olá mundo");
		JexLog.sucesso("Olá mundo");
		JexLog.erroML("Olá mundo ");
		JexLog.avisoML("Olá mundo ");
		JexLog.sucessoML("Olá mundo");
		JexLog.destaque("Olá mundo");
		JexLog.destaqueML("Olá mundo ");
		JexLog.mudarCor(JexLog.corAzul);
		JexLog.imprimir("Olá mundo");
		JexLog.resetarCor();
		JexLog.personalizado(List.of(JexLog.corRoxo, JexLog.fundoVermelhoBrilhante, JexLog.corNegrito), "Olá mundo");
		JexLog.personalizadoML(List.of(JexLog.corCiano, JexLog.fundoAmareloBrilhante), "Olá mundo");
		JexLog.imprimir("");
	}

	private static void testarInput() {
		JexLog.imprimirT("Teste: JexInput", (byte) 1);
		String nome = JexInput.lerEntradaM("Digite seu nome: ");
		JexLog.sucesso("Olá, " + nome + "!");

		JexLog.imprimirML("Digite uma frase qualquer: ");
		String frase = JexInput.lerEntrada();
		JexLog.imprimir("Você digitou: " + frase);
	}

	private static void testarWait() {
		JexLog.imprimirT("Teste: JexWait", (byte) 1);
		JexLog.imprimir("Aguardando 1 segundo...");
		JexWait.congelar(1000);
		JexLog.sucesso("1 segundo se passou!");
	}

	private static void testarTime() {
		JexLog.imprimirT("Teste: JexTime", (byte) 1);
		JexTime tempo = new JexTime();

		JexLog.imprimir("Data atual: " + tempo.getDataAtual());
		JexLog.imprimir("Hora atual: " + tempo.getHorarioAtual());
		JexLog.imprimir("Data e hora: " + tempo.getDataHoraAtual());
		JexLog.imprimir("Ano: " + tempo.getAno() + " | Mês: " + tempo.getMes() + " | Dia: " + tempo.getDia());
		JexLog.imprimir("Dia da semana: " + tempo.getDiaDaSemana());
		JexLog.imprimir("Em São Paulo (America/Sao_Paulo): " + tempo.getDataHoraDeLocal("America/Sao_Paulo"));
	}

	private static void testarProperties() {
		JexLog.imprimirT("Teste: JexProperties", (byte) 1);
		JexProperties jexProps = new JexProperties();
		Properties props = new Properties();
		File arquivo = new File("teste_jex.properties");

		jexProps.definirPropriedade(props, "usuario", "pauloroberto");
		jexProps.definirPropriedade(props, "modo", "desenvolvimento");

		if (jexProps.salvarPropriedades(arquivo, props, "Arquivo de teste do JexProperties")) {
			JexLog.sucesso("Propriedades salvas em: " + arquivo.getAbsolutePath());
		} else {
			JexLog.erro("Erro ao salvar propriedades.");
			totalDeErros++;
			return;
		}

		Properties propsLidas = new Properties();
		if (jexProps.carregarPropriedades(arquivo, propsLidas)) {
			JexLog.sucesso("Propriedades carregadas!");
			JexLog.imprimir("usuario = " + jexProps.obterPropriedade(propsLidas, "usuario", "anonimo"));
			JexLog.imprimir("modo    = " + jexProps.obterPropriedade(propsLidas, "modo", "padrao"));
			JexLog.imprimir("naoExiste = " + jexProps.obterPropriedade(propsLidas, "naoExiste", "valor_padrao"));
		} else {
			JexLog.erro("Erro ao carregar propriedades.");
			totalDeErros++;
		}
	}
}
