import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarLivro(String titulo, String autor, int ano) {
        Livro livro = new Livro(titulo, autor, ano);
        livros.add(livro);
    }

    // Assinatura do método alterada para receber a 'data' (Técnica 4)
    public void realizarEmprestimo(Usuario usuario, String tituloLivro, String data) {
        Livro livro = buscarLivroDisponivel(tituloLivro);

        if (livro != null) {
            Emprestimo emprestimo = new Emprestimo(usuario, livro, data);
            emprestimos.add(emprestimo);
            livro.setDisponivel(false);
            System.out.println("Empréstimo realizado: " + usuario.getNome() + " pegou " + livro.getTitulo());
        } else {
            System.out.println("Livro não disponível.");
        }
    }

    // Método extraído para melhorar a coesão (Técnica 2)
    private Livro buscarLivroDisponivel(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equals(titulo) && livro.isDisponivel()) {
                return livro;
            }
        }
        return null;
    }

    public void listarEmprestimos() {
        for (Emprestimo emprestimo : emprestimos) {
            // Delegação da impressão para o toString do Emprestimo (Técnica 5)
            System.out.println(emprestimo.toString());
        }
    }

    public void relatorioLivros() {
        for (Livro livro : livros) {
            // Delegação da impressão para o toString do Livro (Técnica 5)
            System.out.println(livro.toString());
        }
    }
}