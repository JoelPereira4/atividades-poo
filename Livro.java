public class Livro {
    String titulo;
    String autor;
    int paginas;
    double preco;
    boolean disponivel;

    public double calcularPrecoComDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            return preco;
        }
        return preco - (preco * (percentual / 100.0));
    }
}
