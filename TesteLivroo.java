public class TesteLivroo {
    public static void main(String[] args) {
        Livro l = new Livro();
        l.titulo = "Java Básico";
        l.autor = "Autor A";
        l.paginas = 200;
        l.preco = 100.0;
        l.disponivel = true;

        l.aplicarDesconto(15);
        l.exibirDetalhes();

        l.aplicarDesconto(120);
        l.exibirDetalhes();

        double simulacao = l.calcularPrecoComDesconto(20);
        System.out.println(simulacao);
        System.out.println(l.preco);

        Livro a = new Livro();
        a.titulo = "Java Básico";

        Livro b = new Livro();
        b.titulo = "Java na Prática";

        System.out.println(a.titulo);
        System.out.println(b.titulo);
    }
}
