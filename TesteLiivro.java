public class TesteLiivro {
    public static void main(String[] args) {
        Livro l1 = new Livro("Java Básico", "Autor A", 200, 80.0);
        Livro l2 = new Livro("Estruturas de Dados", "Autor B", 350, 120.0);
        Livro l3 = new Livro();

        l1.setPreco(95.0);
        System.out.println(l1.getPreco());

        l1.setPreco(-10.0);
        System.out.println(l1.getPreco());

        l1.emprestar();
        l1.emprestar();
        l1.devolver();
        l1.devolver();

        Livro[] livros = new Livro[3];
        livros[0] = l1;
        livros[1] = l2;
        livros[2] = l3;

        for (int i = 0; i < livros.length; i++) {
            if (livros[i] != null) {
                livros[i].exibirDetalhes();
            }
        }

        int contadorDisponiveis = 0;
        for (int i = 0; i < livros.length; i++) {
            if (livros[i] != null && livros[i].isDisponivel()) {
                contadorDisponiveis++;
            }
        }
        System.out.println("Livros disponíveis: " + contadorDisponiveis);
    }
}
