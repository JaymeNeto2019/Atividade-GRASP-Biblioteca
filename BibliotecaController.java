public class BibliotecaController {
    private Biblioteca biblioteca;

    public BibliotecaController() {
        this.biblioteca = new Biblioteca();
    }

    /*
     * PADRÃO GRASP UTILIZADO: Controller
     *
     * A classe BibliotecaController funciona como controladora do sistema.
     * Ela recebe as ações principais da aplicação e encaminha para as
     * classes corretas, como Biblioteca, Livro, Usuario e Emprestimo.
     *
     * Dessa forma, a classe Main não fica responsável pelas regras
     * de negócio, apenas inicia a execução do programa.
     *
     * Aplicado nos métodos: cadastrarLivro(), emprestarLivro(),
     * listarLivros() e listarEmprestimos().
     */
    public void cadastrarLivro(Livro livro) {
        biblioteca.cadastrarLivro(livro);
    }

    public void emprestarLivro(Livro livro, Usuario usuario, String data) {
        Emprestimo emprestimo = biblioteca.realizarEmprestimo(livro, usuario, data);

        if (emprestimo != null) {
            System.out.println("Empréstimo realizado com sucesso!");
            emprestimo.exibirResumo();
        }
    }

    public void listarLivros() {
        biblioteca.listarLivros();
    }

    /*
     * PADRÃO GRASP UTILIZADO: Low Coupling
     *
     * A classe Main não acessa diretamente as listas internas da Biblioteca.
     * Ela conversa apenas com o BibliotecaController.
     *
     * Isso reduz o acoplamento, pois mudanças na classe Biblioteca não
     * obrigam mudanças diretas na classe Main.
     *
     * Aplicado neste método: listarEmprestimos().
     */
    public void listarEmprestimos() {
        System.out.println("===== EMPRÉSTIMOS REALIZADOS =====");

        for (Emprestimo emprestimo : biblioteca.getEmprestimos()) {
            emprestimo.exibirResumo();
            System.out.println("------------------------------");
        }
    }
}
