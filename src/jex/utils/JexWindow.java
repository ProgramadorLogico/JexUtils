package jex.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public abstract class JexWindow {
	public static JFrame criarJanela(String titulo, int altura, int largura) {
		JFrame janela = new JFrame();
		
		janela.setSize(altura, largura);
		janela.setTitle(titulo);
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		janela.setLayout(null);
		janela.setLocationRelativeTo(null);
		janela.setVisible(true);

		return janela;
	}

	public static JPanel criarPainel(JFrame janela) {
		JPanel painel = new JPanel();

		painel.setLayout(null);
		painel.setBounds(0, 0, janela.getWidth(), janela.getHeight());

		janela.setContentPane(painel);

		return painel;
	}

	public static boolean posicionarComponente(Component componente, int x, int y, int largura, int altura) {
		if (componente == null) {
			return false;
		}

		componente.setBounds(x, y, largura, altura);
		return true;
	}

	public static boolean adicionarElemento(JPanel painel, Component elemento) {
		if (painel == null || elemento == null) {
			return false;
		}

		painel.add(elemento);
		painel.revalidate();

		return true;
	}

	public static boolean adicionarEvento(JButton botao, ActionListener acao) {
		if (botao == null || acao == null) {
			return false;
		}

		botao.addActionListener(acao);
		return true;
	}
}
