package exercicio5;

import java.util.ArrayList;

class Escola {
    String nome;
    ArrayList<Turma> turmas;

    public Escola(String nome) {
        this.nome = nome;
        this.turmas = new ArrayList<>();
    }

    public void adicionarTurma(Turma t) {
        turmas.add(t);
    }

    public void listarTurmas() {
        System.out.println("Escola: " + nome);
        for (Turma t : turmas) {
            t.listarAlunos();
        }
    }
}