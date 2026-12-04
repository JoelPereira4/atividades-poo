public class Catalogo {
    private Livro[] livros;
    private int quantidade;

    public Catalogo() {
        this.livros = new Livro[5];
        this.quantidade = 0;
    }

    public boolean adicionarLivro(Livro livro) {
        if (livro == null || quantidade >= livros.length) {
            return false;
        }
        livros[quantidade] = livro;
        quantidade++;
        return true;
    }

    public Livro buscarPorTitulo(String titulo) {
        if (titulo == null) {
            return null;
        }
        for (int i = 0; i < livros.length; i++) {
            if (livros[i] != null && titulo.equalsIgnoreCase(livros[i].getTitulo())) {
                return livros[i];
            }
        }
        return null;
    }

    public void imprimirCatalogo() {
        for (int i = 0; i < livros.length; i++) {
            if (livros[i] != null) {
                livros[i].exibirDetalhes();
            }
        }
    }
}
