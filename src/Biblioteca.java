import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    // Encapsular Coleção
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void adicionarLivro(String titulo, String autor, int ano) {
        // Removido inicialização em múltiplas linhas (substituído por construtor parametrizado)
        Livro livro = new Livro(titulo, autor, ano);
        livros.add(livro);
    }

    // Extrair Método: Responsabilidade de buscar o livro foi separada do empréstimo em si.
    private Livro buscarLivroDisponivel(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equals(titulo) && livro.isDisponivel()) {
                return livro;
            }
        }
        return null;
    }

    // Introduzir Parâmetro: O parâmetro dataEmprestimo remove o literal mágico "10/09/2025"
    public void realizarEmprestimo(Usuario usuario, String tituloLivro, String dataEmprestimo) {
        Livro livro = buscarLivroDisponivel(tituloLivro);
        
        if (livro != null) {
            livro.emprestar(); // Mover Método: O livro atualiza sua própria disponibilidade
            
            // Removido inicialização vazia + sets, usando o novo construtor
            Emprestimo emprestimo = new Emprestimo(usuario, livro, dataEmprestimo);
            emprestimos.add(emprestimo);
            
            System.out.println("Empréstimo realizado: " + usuario.getNome() + " pegou " + livro.getTitulo());
        } else {
            System.out.println("Livro não disponível.");
        }
    }

    public void listarEmprestimos() {
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println("Usuário: " + emprestimo.getUsuario().getNome() + 
                               " - Livro: " + emprestimo.getLivro().getTitulo() + 
                               " - Data: " + emprestimo.getData());
        }
    }

    public void relatorioLivros() {
        for (Livro livro : livros) {
            System.out.println(livro.getTitulo() + " - " + livro.getAutor() + " (" + livro.getAno() + ")");
        }
    }
}
