import java.util.ArrayList;
import java.util.List;

interface Emprestavel {
    int prazoEmprestimo();
}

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

class Livro extends ItemAcervo implements Emprestavel {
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

    @Override
    public int prazoEmprestimo() {
        return 14;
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

class KitLeitura implements Emprestavel {
    @Override
    public int prazoEmprestimo() {
        return 7;
    }
}

class LivroDigital extends Livro {
    private double tamanhoMb;

    public LivroDigital(String titulo, String autor, double tamanhoMb) {
        super(titulo, autor);
        this.tamanhoMb = tamanhoMb;
    }

    public double getTamanhoMb() {
        return tamanhoMb;
    }

    @Override
    public String descricao() {
        return super.descricao() + " [" + tamanhoMb + " MB]";
    }

    @Override
    public int prazoEmprestimo() {
        return 21;
    }
}

public class AcervoCompleto {
    static int maiorPrazo(List<Emprestavel> itens) {
        if (itens == null || itens.isEmpty()) {
            return 0;
        }
        int maior = itens.get(0).prazoEmprestimo();
        for (Emprestavel item : itens) {
            if (item.prazoEmprestimo() > maior) {
                maior = item.prazoEmprestimo();
            }
        }
        return maior;
    }

    public static void main(String[] args) {
        Livro livro = new Livro("Java", "Ana");
        Revista revista = new Revista("Tecnologia", 12);

        ItemAcervo a = new Livro("Java", "Ana");
        ItemAcervo b = new Revista("Tecnologia", 12);

        if (a instanceof Livro) {
            System.out.println(((Livro) a).getAutor());
        }
        if (b instanceof Livro) {
            System.out.println(((Livro) b).getAutor());
        }
        System.out.println(b instanceof Livro);

        ItemAcervo[] acervo = new ItemAcervo[3];
        acervo[0] = livro;
        acervo[1] = revista;

        int quantidade = 0;
        for (int i = 0; i < acervo.length; i++) {
            if (acervo[i] != null) {
                System.out.println(acervo[i].descricao());
                quantidade++;
            }
        }
        System.out.println("Quantidade: " + quantidade);

        Emprestavel kit = new KitLeitura();

        ArrayList<Emprestavel> emprestaveis = new ArrayList<>();
        emprestaveis.add(livro);
        emprestaveis.add(kit);

        for (Emprestavel e : emprestaveis) {
            System.out.println("Prazo: " + e.prazoEmprestimo());
        }

        System.out.println("Maior prazo: " + maiorPrazo(emprestaveis));
        System.out.println("Maior prazo (vazia): " + maiorPrazo(new ArrayList<>()));

        LivroDigital digital = new LivroDigital("Java Digital", "Ana", 3.5);
        acervo[2] = digital;
        emprestaveis.add(digital);

        quantidade = 0;
        for (int i = 0; i < acervo.length; i++) {
            if (acervo[i] != null) {
                System.out.println(acervo[i].descricao());
                quantidade++;
            }
        }
        System.out.println("Quantidade: " + quantidade);

        for (Emprestavel e : emprestaveis) {
            System.out.println("Prazo: " + e.prazoEmprestimo());
        }

        System.out.println("Maior prazo final: " + maiorPrazo(emprestaveis));
    }
}
