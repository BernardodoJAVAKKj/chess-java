package org.example.Entidades;

public class Rainha extends Pecas {


    private final int possibleStep = 8;


    @Override
    public boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro) {
        boolean movimentoReto = getLinha() == novaLinha || getColuna() == novaColuna;
        boolean movimentoDiagonal = Math.abs(novaLinha - getLinha()) ==
                Math.abs(novaColuna - getColuna());

        if (movimentoReto || movimentoDiagonal) {
            return tabuleiro.caminhoLivre(getLinha(), getColuna(), novaLinha, novaColuna);
        }

        return false;
    }
}

