package org.example.Entidades;

import org.example.Enum.Cor;

public abstract class Pecas {

    private Cor cor;
    private int linha;
    private int coluna;

    public abstract boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro);


    public int getLinha() {
        return linha;
    }

    public void setLinha(int linha) {
        this.linha = linha;
    }

    public int getColuna() {
        return coluna;
    }

    public void setColuna(int coluna) {
        this.coluna = coluna;
    }


    public void setCor(Cor cor) {
        this.cor = cor;
    }

    public Cor getCor() {
        return cor;
    }
}