package exercicio1;

public class Emprestimo {
    private Livro livro;
    private Leitor leitor;
    private int dataEmprestimo;
    private int dataDevolucao;


    public Emprestimo (Livro livro, Leitor leitor, int dataEmprestimo, int dataDevolucao){
        this.livro = livro;
        this.leitor = leitor;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao; 
    }

    public void livroEmprestado(){
    System.out.println("Livro emprestado: " + livro.getTitulo() + " para " + leitor.getNome() );
    }
    
    public Livro getLivro(){
        return livro;
    }

    public Leitor getLeitor(){
        return leitor;
    }


    public int getDataEmprestimo (){
        return  dataEmprestimo;
    }

    public int getDataDevolucao(){
        return dataDevolucao;
    }
}
