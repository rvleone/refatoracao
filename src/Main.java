public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.adicionarLivro("O Senhor dos Anéis", "J. R. R. Tolkien", 1954);
        b.adicionarLivro("Refatoração", "Martin Fowler", 2020);

        Usuario u = new Usuario("Maria", 21, "maria@gmail.com");

        // Passando a data como parâmetro ao realizar o empréstimo
        b.realizarEmprestimo(u, "O Senhor dos Anéis", "10/09/2025");
        b.realizarEmprestimo(u, "Refatoração", "12/09/2025");
        
        System.out.println("\n--- Lista de Empréstimos ---");
        b.listarEmprestimos();
    }
}