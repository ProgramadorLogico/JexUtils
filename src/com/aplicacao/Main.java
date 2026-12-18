package com.aplicacao;

import jex.utils.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public final class Main extends JexWindow {
	public static void main(String[] args) {
		JFrame janela = criarJanela("Minha aplicação", 500, 250);
		JPanel painel = criarPainel(janela);
		JButton bntSair = new JButton("Sair");
		JButton bntIniciar = new JButton("Iniciar");

		adicionarElemento(painel, bntSair);
		adicionarElemento(painel, bntIniciar);

		adicionarEvento(bntIniciar, new bntIniciarEvento());
		adicionarEvento(bntSair, new bntSairEvento());

		posicionarComponente(bntIniciar, 0, 0, 100, 50);
		posicionarComponente(bntSair, 0, 50, 100, 50);
	}

	static class bntIniciarEvento implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			JexLog.imprimir("Iniciando aplicação...");
		}
	}

	static class bntSairEvento implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			JexLog.imprimir("Fechando aplicação...");
			System.exit(0);
		}
	}
}
