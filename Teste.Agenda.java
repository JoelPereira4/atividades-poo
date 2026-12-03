public class TesteAgenda {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();

        agenda.armazenarPessoa("Ana", 20, 1.65f);
        agenda.armazenarPessoa("Bruno", 25, 1.80f);
        agenda.armazenarPessoa("Carla", 22, 1.70f);

        System.out.println("--- Agenda inicial ---");
        agenda.imprimirAgenda();

        System.out.println("\n--- Buscando Bruno ---");
        Pessoa encontrada = agenda.buscarPessoa("Bruno");
        if (encontrada != null) {
            encontrada.imprimirDados();
        }

        agenda.removerPessoa("Bruno");
        System.out.println("\n--- Agenda apos remover Bruno ---");
        agenda.imprimirAgenda();
    }
}

