public class MainColecao {
    public static void main(String[] args) {
        AgendaColecao agenda = new AgendaColecao();

        agenda.armazenarPessoa("Lucas", 21, 1.75f);
        agenda.armazenarPessoa("Mariana", 24, 1.68f);
        agenda.armazenarPessoa("Rafael", 19, 1.82f);

        System.out.println("=== Contatos cadastrados ===");
        agenda.imprimirAgenda();

        System.out.println("\n=== Busca por Mariana ===");
        Contato resultado = agenda.buscarPessoa("Mariana");
        if (resultado != null) {
            resultado.imprimirDados();
        } else {
            System.out.println("Contato nao localizado.");
        }

        System.out.println("\n=== Removendo Rafael ===");
        agenda.removerPessoa("Rafael");
        agenda.imprimirAgenda();
    }
}
