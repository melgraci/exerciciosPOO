package exercicio4;

public class Main {
    public static void main(String[] args) {
     System.out.println("\n AGENDA ");

        Agenda agenda = new Agenda("Pessoal");

        Contato c1 = new Contato("Maria Rosa", "99999-1111");
        Contato c2 = new Contato("João", "98888-2222");

        agenda.adicionarContato(c1);
        agenda.adicionarContato(c2);
        agenda.listarContatos();
    }
}
