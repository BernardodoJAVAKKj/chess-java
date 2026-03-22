package org.example.Service;

import org.example.Entidades.Jogador;
import org.example.Entidades.Pecas;

public class PecasService {

    public void definirCorPecas(Jogador jogador) {
        if (jogador.getPecas() == null || jogador.getPecas().isEmpty()) {
            return;
        }

        for (Pecas p : jogador.getPecas()) {
            p.setCor(jogador.getCor());
        }
    }

    public int PosicaoPeca(Pecas p) {


        return 0;
    }
}