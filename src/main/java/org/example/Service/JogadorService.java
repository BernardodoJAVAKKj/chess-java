package org.example.Service;

import org.example.Entidades.Jogador;
import org.example.Enum.Cor;

import java.util.Scanner;

public class JogadorService {

    private Scanner sc = new Scanner(System.in);
    public void cadastrar(Jogador jogador1, Jogador jogador2) {

        System.out.println("Cadastro de Jogadores");

        // Jogador 1
        System.out.print("Insira o nome do jogador 1 (Brancas): ");
        jogador1.setNome(sc.nextLine());
        jogador1.setCor(Cor.WHITE);
        System.out.println(jogador1.getNome() + " cadastrado com sucesso!");

        // Jogador 2
        System.out.print("Insira o nome do jogador 2 (Pretas): ");
        jogador2.setNome(sc.nextLine());
        jogador2.setCor(Cor.BLACK);
        System.out.println(jogador2.getNome() + " cadastrado com sucesso!");
    }
}