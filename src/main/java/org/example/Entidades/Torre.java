package org.example.Entidades;

public class Torre extends Pecas {


    private final int possibleStep = 8;


    @Override
    public boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro) {
        if (getLinha() == novaLinha || getColuna() == novaColuna) {
            return tabuleiro.caminhoLivre(getLinha(), getColuna(), novaLinha, novaColuna);
        }
        return false;
    }
}
