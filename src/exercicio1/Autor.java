package exercicio1; 

public class Autor extends Pessoa {
    private String biografia;

    public Autor(String nome, String email) {
        super(nome, email);
    }

    @Override
    public void cadastroPessoa() {
        System.out.println("Cadastro do autor: " + getNome() + " Email do autor: " + getEmail() + "biografia: " + getBiografia());
    }


    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }
}