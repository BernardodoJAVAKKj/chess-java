package org.example.Entidades;

public class Rei extends Pecas {


    private final int possibleStep = 1;


    @Override
    public boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro) {
        int dL = Math.abs(novaLinha - getLinha());
        int dC = Math.abs(novaColuna - getColuna());

        return dL <= 1 && dC <= 1;
    }
}
