package org.example.Principal;

import org.example.Entidades.*;
import org.example.Service.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Tabuleiro tabuleiro = new Tabuleiro();
        XadrezService jogo = new XadrezService(tabuleiro);
        JogadorService jogadorService = new JogadorService();

        Jogador j1 = new Jogador();
        Jogador j2 = new Jogador();

        Scanner sc = new Scanner(System.in);

        // cadastro
        jogadorService.cadastrar(j1, j2);

        inicializarPecas(tabuleiro);

        // loop do jogo
        while (true) {

            tabuleiro.imprimirTabuleiro();

            System.out.println("\nEscolha a peça (linha coluna): ");
            int oL = sc.nextInt();
            int oC = sc.nextInt();

            Pecas p = tabuleiro.getPeca(oL, oC);

            // valida seleção
            if (p == null) {
                System.out.println("Não tem peça aí.");
                continue;
            }

            if (p.getCor() != jogo.getTurnoAtual()) {
                System.out.println("Essa peça não é sua.");
                continue;
            }

            System.out.println("Peça selecionada: " + p.getClass().getSimpleName());

            System.out.println("Digite o destino (linha coluna): ");
            int dL = sc.nextInt();
            int dC = sc.nextInt();

            boolean sucesso = jogo.moverPeca(oL, oC, dL, dC);

            if (!sucesso) {
                System.out.println("Jogada inválida, tente novamente.\n");
            }
        }
    }


    public static void inicializarPecas(Tabuleiro tabuleiro) {

        // (testar movimento)
        Pecas torre1 = new Torre();
        torre1.setCor(org.example.Enum.Cor.WHITE);

        Pecas torre2 = new Torre();
        torre2.setCor(org.example.Enum.Cor.BLACK);

        tabuleiro.colocarPeca(torre1, 0, 0);
        tabuleiro.colocarPeca(torre2, 7, 7);
    }
}