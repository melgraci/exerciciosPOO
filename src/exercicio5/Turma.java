package exercicio5;

import java.util.ArrayList;

class Turma {
    String nome;
    String horario;
    ArrayList<Aluno> alunos;

    public Turma(String nome, String horario) {
        this.nome = nome;
        this.horario = horario;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno a) {
        alunos.add(a);
    }

    public void listarAlunos() {
        System.out.println("Turma: " + nome + " - " + horario);
        for (Aluno a : alunos) {
            a.exibir();
        }
    }
}