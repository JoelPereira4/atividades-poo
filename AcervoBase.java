abstract class ItemAcervo {
    private String titulo;

    public ItemAcervo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract String descricao();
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

    @Override
    public String descricao() {
        return "Livro - " + getTitulo() + " / " + autor;
    }

    public String descricao(String prefixo) {
        return prefixo + descricao();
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

    @Override
    public String descricao() {
        return "Revista - " + getTitulo() + " (edicao " + edicao + ")";
    }
}

public class AcervoBase {
    public static void main(String[] args) {
        Livro livro = new Livro("Java", "Ana");
        Revista revista = new Revista("Tecnologia", 12);

        System.out.println(livro.getTitulo() + " - " + livro.getAutor());
        System.out.println(revista.getTitulo() + " - " + revista.getEdicao());

        System.out.println(livro.descricao());
        System.out.println(revista.descricao());
        System.out.println(livro.descricao("Destaque: "));

        ItemAcervo item = new Livro("Java", "Ana");
        System.out.println(item.descricao());

        item = new Revista("Tecnologia", 12);
        System.out.println(item.descricao());
    }
}
