public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionarLivro("O Senhor dos Anéis", "J. R. R. Tolkien", 1954);
        biblioteca.adicionarLivro("Refatoração", "Martin Fowler", 2020);

        // Uso do construtor parametrizado substituindo instanciação vazia
        Usuario usuario = new Usuario("Maria", 21, "maria@gmail.com");

        // Literal mágica para data passada via parâmetro
        String dataHoje = "10/09/2025"; 
        
        biblioteca.realizarEmprestimo(usuario, "O Senhor dos Anéis", dataHoje);
        biblioteca.realizarEmprestimo(usuario, "Refatoração", dataHoje);

        biblioteca.listarEmprestimos();
    }
}
