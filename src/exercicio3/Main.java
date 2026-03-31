package exercicio3;

public class Main {
    public static void main(String[] args) {
    System.out.println("=== TIME E JOGADORES ===");

        Time time = new Time("Brasil");

        Jogador j1 = new Jogador("Neymar", 31, "Atacante");
        Jogador j2 = new Jogador("Casemiro", 32, "Goleiro");
        Jogador j3 = new Jogador("Alisson", 31, "Goleiro");

        time.adicionarJogador(j1);
        time.adicionarJogador(j2);
        time.adicionarJogador(j3);

        time.listarJogadores();
    }
}
