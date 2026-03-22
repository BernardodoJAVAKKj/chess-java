package org.example.Entidades;

public class Bispo extends Pecas {


    private final int possibleStep = 8;


    @Override
    public boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro) {
        if (Math.abs(novaLinha - getLinha()) ==
                Math.abs(novaColuna - getColuna())) {

            return tabuleiro.caminhoLivre(getLinha(), getColuna(), novaLinha, novaColuna);
        }
        return false;
    }
}
