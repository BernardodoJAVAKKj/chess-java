package org.example.Entidades;

import org.example.Enum.Cor;

public class Peao extends Pecas {


    @Override
    public boolean movimentoValido(int novaLinha, int novaColuna, Tabuleiro tabuleiro) {

        int direcao = (getCor() == Cor.WHITE) ? 1 : -1;

        // andar pra frente (sem captura)
        if (novaColuna == getColuna() &&
                novaLinha == getLinha() + direcao &&
                tabuleiro.getPeca(novaLinha, novaColuna) == null) {
            return true;
        }

        // captura diagonal
        if (Math.abs(novaColuna - getColuna()) == 1 &&
                novaLinha == getLinha() + direcao &&
                tabuleiro.getPeca(novaLinha, novaColuna) != null) {
            return true;
        }

        return false;
    }
    }