package exercicio3;

class Jogador {
    String nome;
    int idade;
    String posicao;

    public Jogador(String nome, int idade, String posicao) {
        this.nome = nome;
        this.idade = idade;
        this.posicao = posicao;
    }

    public void exibir() {
        System.out.println(nome + " - " + posicao + " (" + idade + " anos)");
    }
}