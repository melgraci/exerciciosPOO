package exercicio1;

public class Leitor extends Pessoa{
    private int matricula;



    public int getMatricula(){
        return matricula;
    }
    public Leitor(String nome, String email, int matricula) {
        super(nome, email);
        this.matricula = matricula;

    }


    @Override
    public void cadastroPessoa(){
         System.out.println("Cadastro do Leitor: " + getNome() + " E-mail do Leitor: " + getEmail() + "Matricula leitor: " + getMatricula());

    }


}
