public class Liivro {
    private String titulo;
    private String autor;
    private int paginas;
    private double preco;
    private boolean disponivel;

    public Livro() {
        this.disponivel = true;
    }

    public Livro(String titulo, String autor, int paginas, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.preco = preco >= 0 ? preco : 0.0;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido.");
        }
    }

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
        this.preco = this.preco - (this.preco * (percentual / 100.0));
    }

    public double calcularPrecoComDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Desconto inválido.");
            return this.preco;
        }
        return this.preco - (this.preco * (percentual / 100.0));
    }

    public boolean emprestar() {
        if (this.disponivel) {
            this.disponivel = false;
            System.out.println("Empréstimo realizado com sucesso.");
            return true;
        }
        System.out.println("Não foi possível emprestar: livro já está emprestado.");
        return false;
    }

    public boolean devolver() {
        if (!this.disponivel) {
            this.disponivel = true;
            System.out.println("Devolução realizada com sucesso.");
            return true;
        }
        System.out.println("Não foi possível devolver: livro já está disponível.");
        return false;
    }
}
