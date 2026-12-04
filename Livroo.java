public class Livroo {
    String titulo;
    String autor;
    int paginas;
    double preco;
    boolean disponivel;

    public void exibirDetalhes() {
        System.out.println("Título: " + titulo
                + " | Autor: " + autor
                + " | Páginas: " + paginas
                + " | Preço: " + preco
                + " | Disponível: " + disponivel);
    }

    public void aplicarDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Desconto inválido.");
            return;
        }
        preco = preco - (preco * (percentual / 100.0));
    }

    public double calcularPrecoComDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Desconto inválido.");
            return preco;
        }
        return preco - (preco * (percentual / 100.0));
    }
}
