package exercicio5;

public class Main {
     public static void main(String[] args) {
    System.out.println("\n=== ESCOLA DE MÚSICA ===");

       
        Instrumento violao = new Violao("Yamaha");
        Instrumento bateria = new Bateria("Pearl");
        Instrumento teclado = new Teclado("Pearl");

       
        Aluno a1 = new Aluno("Ana Maria", 15, violao);
        Aluno a2 = new Aluno("Bruno", 17, bateria);
        Aluno a3 = new Aluno("Carla", 16, teclado);

        Turma turma1 = new Turma("Iniciantes", "13:00");
        turma1.adicionarAluno(a1);
        turma1.adicionarAluno(a2);

        Turma turma2 = new Turma("Avançado", "16:00");
        turma2.adicionarAluno(a3);

        Escola escola = new Escola("Escola Musical Som");

        escola.adicionarTurma(turma1);
        escola.adicionarTurma(turma2);
        escola.listarTurmas();
    }
}
