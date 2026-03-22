package org.example.Entidades;

public class Cavalo extends Pecas {


    private final int possibleStep = 3;


    @Override
    public boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro) {
        int dL = Math.abs(novaLinha - getLinha());
        int dC = Math.abs(novaColuna - getColuna());

        return (dL == 2 && dC == 1) || (dL == 1 && dC == 2);
    }
}



