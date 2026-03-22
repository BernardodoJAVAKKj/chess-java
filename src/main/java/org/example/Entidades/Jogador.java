package org.example.Entidades;

import org.example.Enum.Cor;

import java.util.List;

public class Jogador {

    private String nome;
    private Cor cor;
    private List<Pecas> pecas;

    public Cor getCor() {
        return cor;
    }

    public void setCor(Cor cor) {
        this.cor = cor;
    }

    public List<Pecas> getPecas() {
        return pecas;
    }

    public void setPecas(List<Pecas> pecas) {
        this.pecas = pecas;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
}