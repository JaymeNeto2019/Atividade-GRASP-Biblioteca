public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private String dataEmprestimo;

    public Emprestimo(Livro livro, Usuario usuario, String dataEmprestimo) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
    }

    /*
     * PADRÃO GRASP UTILIZADO: High Cohesion
     *
     * A classe Emprestimo possui apenas responsabilidades relacionadas
     * ao empréstimo de um livro, como guardar o livro, o usuário,
     * a data e exibir o resumo do empréstimo.
     *
     * Isso atende ao princípio de Alta Coesão, pois a classe não mistura
     * responsabilidades de cadastro, menu ou controle do sistema.
     *
     * Aplicado neste método: exibirResumo().
     */
    public void exibirResumo() {
        System.out.println("Livro: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Usuário: " + usuario.getNome());
        System.out.println("Matrícula: " + usuario.getMatricula());
        System.out.println("Data do empréstimo: " + dataEmprestimo);
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
