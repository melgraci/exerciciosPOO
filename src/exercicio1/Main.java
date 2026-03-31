package exercicio1;


public class Main {
    public static void main(String[] args) {
       
     
        Autor autor1 = new Autor("Machado de Assis", "machado@email.com");
        autor1.setBiografia("Um dos maiores escritores brasileiros.");
        autor1.cadastroPessoa();

       
        Leitor leitor1 = new Leitor("Melissa", "melissa@email.com", 123);
        leitor1.cadastroPessoa();

        
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        livro1.dadosDoLivro();

       
        Emprestimo emprestimo1 = new Emprestimo(livro1, leitor1, 20260331, 20260415);
        emprestimo1.livroEmprestado();

        
        Biblioteca biblioteca = new Biblioteca("Biblioteca Municipal");
        biblioteca.adicionarLivro(livro1);
        biblioteca.registrarEmprestimo(emprestimo1);

        
        System.out.println("\n--- Livros da Biblioteca ---");
        biblioteca.listarLivros();

        System.out.println("\n--- Empréstimos da Biblioteca ---");
        biblioteca.listarEmprestimos();
        
    }
}
