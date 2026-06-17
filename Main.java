public class Main {
    public static void main(String[] args) {
        BibliotecaController controller = new BibliotecaController();

        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis");
        Livro livro2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry");
        Livro livro3 = new Livro("Capitães da Areia", "Jorge Amado");

        Usuario usuario1 = new Usuario("Jayme Bernardino", "2026001");

        controller.cadastrarLivro(livro1);
        controller.cadastrarLivro(livro2);
        controller.cadastrarLivro(livro3);

        controller.listarLivros();

        System.out.println();
        controller.emprestarLivro(livro2, usuario1, "16/06/2026");

        System.out.println();
        controller.listarLivros();
    }
}
