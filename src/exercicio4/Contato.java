package exercicio4;

class Contato {
    String nome;
    String telefone;

    public Contato(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public void exibir() {
        System.out.println(nome + " - " + telefone);
    }
}