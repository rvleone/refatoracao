public class Emprestimo {
    private Usuario usuario;
    private Livro livro;
    private String data;

    public Emprestimo(Usuario usuario, Livro livro, String data) {
        this.usuario = usuario;
        this.livro = livro;
        this.data = data;
    }

    @Override
    public String toString() {
        return "Usuário: " + usuario.getNome() + " | Livro: " + livro.getTitulo() + " | Data: " + data;
    }
}