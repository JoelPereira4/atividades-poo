public class TesteCatalogo {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        catalogo.adicionarLivro(new Livro("Java Básico", "Autor A", 200, 80.0));
        catalogo.adicionarLivro(new Livro("POO na Prática", "Autor B", 310, 110.0));

        Livro encontrado = catalogo.buscarPorTitulo("Java Básico");
        if (encontrado != null) {
            encontrado.emprestar();
        }

        catalogo.imprimirCatalogo();
    }
}
