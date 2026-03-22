package org.example.Entidades;

import org.example.Enum.Cor;

public class Tabuleiro {

    private Pecas[][] tabuleiro = new Pecas[8][8];

    public void colocarPeca(Pecas p, int linha, int coluna) {
        tabuleiro[linha][coluna] = p;
        p.setLinha(linha);
        p.setColuna(coluna);
    }

    public Pecas getPeca(int linha, int coluna) {
        return tabuleiro[linha][coluna];
    }

    public void imprimirTabuleiro() {
        System.out.println("  0 1 2 3 4 5 6 7");

        for (int i = 0; i < 8; i++) {
            System.out.print(i + " ");

            for (int j = 0; j < 8; j++) {
                Pecas p = tabuleiro[i][j];

                if (p == null) {
                    System.out.print("- ");
                } else {
                    String simbolo = p.getClass().getSimpleName().substring(0, 1);

                    if (p.getCor() == Cor.WHITE) {
                        System.out.print(simbolo.toUpperCase() + " ");
                    } else {
                        System.out.print(simbolo.toLowerCase() + " ");
                    }
                }
            }
            System.out.println();
        }
    }
    public boolean caminhoLivre(int linhaOrigem, int colunaOrigem, int linhaDestino, int colunaDestino) {

        int dLinha = Integer.compare(linhaDestino, linhaOrigem);
        int dColuna = Integer.compare(colunaDestino, colunaOrigem);

        int linhaAtual = linhaOrigem + dLinha;
        int colunaAtual = colunaOrigem + dColuna;

        while (linhaAtual != linhaDestino || colunaAtual != colunaDestino) {

            if (tabuleiro[linhaAtual][colunaAtual] != null) {
                return false; // tem peça no caminho
            }

            linhaAtual += dLinha;
            colunaAtual += dColuna;
        }

        return true; // caminho livre
    }

    //REMOVER PECA
    public void removerPeca(int linha, int coluna) {
        tabuleiro[linha][coluna] = null;
    }
}