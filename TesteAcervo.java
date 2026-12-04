class ItemAcervo {
    private String titulo;

    public ItemAcervo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String descricao() {
        return titulo;
    }
}

class Livro extends ItemAcervo {
    private String autor;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }
}

class Revista extends ItemAcervo {
    private int edicao;

    public Revista(String titulo, int edicao) {
        super(titulo);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }
}

public class TesteAcervo {
    public static void main(String[] args) {
        ItemAcervo item = new ItemAcervo("O Cortiço");
        System.out.println(item.descricao());

        Livro livro = new Livro("Java", "Ana");
        System.out.println(livro.getTitulo() + " - " + livro.getAutor());

        Revista revista = new Revista("Tecnologia", 12);
        System.out.println(revista.getTitulo() + " - " + revista.getEdicao());
    }
}
