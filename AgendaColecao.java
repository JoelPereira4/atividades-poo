import java.util.ArrayList;

public class AgendaColecao {
    private ArrayList<Contato> contatos;

    
    public AgendaColecao() {
        this.contatos = new ArrayList<>();
    }

    public void armazenarPessoa(String nome, int idade, float altura) {
        Contato novoContato = new Contato(nome, idade, altura);
        contatos.add(novoContato);
    }

    public void removerPessoa(String nome) {
        boolean removida = contatos.removeIf(c -> c.getNome().equalsIgnoreCase(nome));
        if (!removida) {
            System.out.println("Nenhum contato encontrado com o nome: " + nome);
        }
    }

    public Contato buscarPessoa(String nome) {
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public void imprimirAgenda() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado na agenda.");
            return;
        }
        for (Contato c : contatos) {
            c.imprimirDados();
        }
    }
}
