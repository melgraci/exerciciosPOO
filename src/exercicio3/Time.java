package exercicio3;

import java.util.ArrayList;

class Time {
    String nome;
    ArrayList<Jogador> jogadores;

    public Time(String nome) {
        this.nome = nome;
        this.jogadores = new ArrayList<>();
    }

    public void adicionarJogador(Jogador j) {
        jogadores.add(j);
    }

    public void listarJogadores() {
        System.out.println("Time: " + nome);
        for (Jogador j : jogadores) {
            j.exibir();
        }
    }
}