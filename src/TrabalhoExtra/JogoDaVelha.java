package TrabalhoExtra;

import java.util.Random;

import java.util.Scanner;

public class JogoDaVelha {

	public JogoDaVelha() {

		Scanner scanner = new Scanner(System.in);

		int tamanho = 3;

		char[][] tabuleiro = new char[tamanho][tamanho];

		preencherTabuleiro(tabuleiro);

		char simboloUsuario = escolherSimbolo(scanner);

		char simboloComputador = definirSimboloComputador(simboloUsuario);

		jogar(scanner, tabuleiro, simboloUsuario, simboloComputador);

		scanner.close();
	}

	private void preencherTabuleiro(char[][] tabuleiro) {

		for (int linha = 0; linha < tabuleiro.length; linha++) {

			for (int coluna = 0; coluna < tabuleiro.length; coluna++) {

				tabuleiro[linha][coluna] = ' ';
			}
		}
	}

	private void imprimirTabuleiro(char[][] tabuleiro) {

		for (int linha = 0; linha < tabuleiro.length; linha++) {

			for (int coluna = 0; coluna < tabuleiro[linha].length; coluna++) {

				char simbolo = tabuleiro[linha][coluna];

				if (simbolo == ' ' && linha < 2) {

					simbolo = '_';
				}

				System.out.print(simbolo);

				if (coluna < 2) {

					System.out.print("|");
				}
			}

			System.out.println();
		}

		System.out.println();
	}

	private boolean posicaoLivre(char[][] tabuleiro, int linha, int coluna) {

		return tabuleiro[linha][coluna] == ' ';
	}

	private char escolherSimbolo(Scanner scanner) {

		char simbolo;

		do {

			System.out.println("Escolha seu símbolo (X ou O):");

			simbolo = scanner.next().toUpperCase().charAt(0);

		} while (simbolo != 'X' && simbolo != 'O');

		return simbolo;
	}

	private char definirSimboloComputador(char simboloUsuario) {

		if (simboloUsuario == 'X') {

			return 'O';

		} else {

			return 'X';
		}
	}

	private void jogadaUsuario(Scanner scanner, char[][] tabuleiro, char simbolo) {

		int linha;

		int coluna;

		boolean jogou = false;

		do {

			System.out.println("Digite a linha (1 a 3)");

			linha = scanner.nextInt();

			System.out.println("Digite a coluna (1 a 3)");

			coluna = scanner.nextInt();

			if (linha >= 1 && linha <= 3 && coluna >= 1 && coluna <= 3) {

				linha = linha - 1;

				coluna = coluna - 1;

				if (posicaoLivre(tabuleiro, linha, coluna)) {

					tabuleiro[linha][coluna] = simbolo;

					jogou = true;

				} else {

					System.out.println("Posição ocupada, escolha outra.");
				}

			} else {

				System.out.println("Posição inválida! Digite valores entre 1 e 3.");
			}

		} while (!jogou);
	}

	private void jogadaComputador(char[][] tabuleiro, char simbolo) {

		Random random = new Random();

		boolean jogou = false;

		do {

			int linha = random.nextInt(3);

			int coluna = random.nextInt(3);

			if (posicaoLivre(tabuleiro, linha, coluna)) {

				tabuleiro[linha][coluna] = simbolo;

				jogou = true;
			}

		} while (!jogou);
	}

	private void jogar(Scanner scanner, char[][] tabuleiro, char simboloUsuario, char simboloComputador) {

		while (!tabuleiroCheio(tabuleiro)) {

			jogadaUsuario(scanner, tabuleiro, simboloUsuario);

			imprimirTabuleiro(tabuleiro);

			if (venceu(tabuleiro, simboloUsuario)) {

				System.out.println("Você venceu!");

				return;
			}

			if (!tabuleiroCheio(tabuleiro)) {

				jogadaComputador(tabuleiro, simboloComputador);

				imprimirTabuleiro(tabuleiro);

				if (venceu(tabuleiro, simboloComputador)) {

					System.out.println("O computador venceu!");

					return;
				}
			}
		}

		System.out.println("Deu velha!");
	}

	private boolean venceuNasLinhas(char[][] tabuleiro, char simbolo) {

		for (int linha = 0; linha < tabuleiro.length; linha++) {

			if (tabuleiro[linha][0] == simbolo && tabuleiro[linha][1] == simbolo && tabuleiro[linha][2] == simbolo) {

				return true;
			}
		}

		return false;
	}

	private boolean venceuNasColunas(char[][] tabuleiro, char simbolo) {

		for (int coluna = 0; coluna < tabuleiro.length; coluna++) {

			if (tabuleiro[0][coluna] == simbolo && tabuleiro[1][coluna] == simbolo && tabuleiro[2][coluna] == simbolo) {

				return true;
			}
		}

		return false;
	}

	private boolean venceuNasDiagonais(char[][] tabuleiro, char simbolo) {

		if (tabuleiro[0][0] == simbolo && tabuleiro[1][1] == simbolo && tabuleiro[2][2] == simbolo) {

			return true;
		}

		if (tabuleiro[0][2] == simbolo && tabuleiro[1][1] == simbolo && tabuleiro[2][0] == simbolo) {

			return true;
		}

		return false;
	}

	private boolean venceu(char[][] tabuleiro, char simbolo) {

		return venceuNasLinhas(tabuleiro, simbolo) || venceuNasColunas(tabuleiro, simbolo)
				|| venceuNasDiagonais(tabuleiro, simbolo);
	}

	private boolean tabuleiroCheio(char[][] tabuleiro) {

		for (int linha = 0; linha < tabuleiro.length; linha++) {

			for (int coluna = 0; coluna < tabuleiro[linha].length; coluna++) {

				if (posicaoLivre(tabuleiro, linha, coluna)) {

					return false;
				}
			}
		}

		return true;
	}

	public static void main(String[] args) {

		new JogoDaVelha();
	}
}
