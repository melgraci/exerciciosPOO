package exercicio4;

import java.util.ArrayList;

class Agenda {
    String nome;
    ArrayList<Contato> contatos;

    public Agenda(String nome) {
        this.nome = nome;
        this.contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato c) {
        contatos.add(c);
    }

    public void listarContatos() {
        System.out.println("Agenda: " + nome);
        for (Contato c : contatos) {
            c.exibir();
        }
    }
}