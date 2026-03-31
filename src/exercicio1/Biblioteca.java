
package exercicio1;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nome; 
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;

    public Biblioteca(String nome){
        this.nome = nome;
         this.livros = new ArrayList<>();
        this.emprestimos = new ArrayList<>();

    }  

    public String getNome() {
        return nome;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void registrarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public void listarLivros() {
        for (Livro l : livros) {
            System.out.println(l.getTitulo() + " - " + l.getAutor());
        }
    }

    public void listarEmprestimos() {
        for (Emprestimo e : emprestimos) {
            e.livroEmprestado();
        }
    }

   
 

}