package exercicio5;

class Aluno {
    String nome;
    int idade;
    Instrumento instrumento;

    public Aluno(String nome, int idade, Instrumento instrumento) {
        this.nome = nome;
        this.idade = idade;
        this.instrumento = instrumento;
    }

    public void exibir() {
        System.out.println(nome + " - " + idade + " anos");
        instrumento.tocar();
    }
}