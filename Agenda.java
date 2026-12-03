public class Agenda {
    private Pessoa[] pessoas;

    public Agenda() {
        this.pessoas = new Pessoa[10];
    }
    

    public void armazenarPessoa(String nome, int idade, float altura) {
        for (int i = 0; i < pessoas.length; i++) {
            if (pessoas[i] == null) {
                pessoas[i] = new Pessoa(nome, idade, altura);
                return;
            }
        }
        System.out.println("Agenda cheia! Nao foi possivel adicionar " + nome + ".");
    }

    public void removerPessoa(String nome) {
        for (int i = 0; i < pessoas.length; i++) {
            if (pessoas[i] != null && pessoas[i].getNome().equalsIgnoreCase(nome)) {
                pessoas[i] = null;
                return;
            }
        }
        System.out.println("Pessoa nao encontrada para remocao: " + nome);
    }

    public Pessoa buscarPessoa(String nome) {
        for (int i = 0; i < pessoas.length; i++) {
            if (pessoas[i] != null && pessoas[i].getNome().equalsIgnoreCase(nome)) {
                return pessoas[i];
            }
        }
        return null;
    }

    public void imprimirAgenda() {
        boolean vazia = true;
        for (int i = 0; i < pessoas.length; i++) {
            if (pessoas[i] != null) {
                pessoas[i].imprimirDados();
                vazia = false;
            }
        }
        if (vazia) {
            System.out.println("Agenda vazia.");
        }
    }
}
