import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    /*
     * PADRÃO GRASP UTILIZADO: Creator
     *
     * A classe Biblioteca cria objetos Emprestimo porque ela registra,
     * armazena e controla a lista de empréstimos realizados.
     *
     * De acordo com o GRASP Creator, uma classe deve criar objetos
     * quando ela contém, agrega ou usa diretamente esses objetos.
     *
     * Aplicado neste método: realizarEmprestimo().
     */
    public Emprestimo realizarEmprestimo(Livro livro, Usuario usuario, String data) {
        if (!livro.isDisponivel()) {
            System.out.println("O livro não está disponível para empréstimo.");
            return null;
        }

        livro.emprestar();
        Emprestimo emprestimo = new Emprestimo(livro, usuario, data);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void listarLivros() {
        System.out.println("===== LIVROS CADASTRADOS =====");

        for (Livro livro : livros) {
            String status = livro.isDisponivel() ? "Disponível" : "Emprestado";
            System.out.println(livro.getTitulo() + " - " + livro.getAutor() + " | " + status);
        }
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}
