package exercicio2;

public class Cliente {
    private String nome;
    private String email;
    private int cpf;

    public Cliente(int cpf, String email, String nome) {
        this.cpf = cpf;
        this.email = email;
        this.nome = nome;
    }
  
    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public int getCpf() {
        return cpf;
    }

     public void dadosDoCliente() {
        System.out.println("Nome: " + nome + ", Email: " + email + ", CPF: " + cpf);
    }
}
