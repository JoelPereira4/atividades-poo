public class TesteLivro {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Java Básico";
        livro1.autor = "Autor A";
        livro1.paginas = 200;
        livro1.preco = 75.0;
        livro1.disponivel = true;

        Livro livro2 = new Livro();
        livro2.titulo = "POO na Prática";
        livro2.autor = "Autor B";
        livro2.paginas = 320;
        livro2.preco = 110.0;
        livro2.disponivel = false;

        System.out.println(livro1.titulo + " - R$ " + livro1.preco);
        System.out.println(livro2.titulo + " - R$ " + livro2.preco);
    }
}
