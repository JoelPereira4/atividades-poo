public class TesteEmpregado {
    public static void main(String[] args) {
        Empregado emp1 = new Empregado("Carlos", "Silva", 2500.0);
        Empregado emp2 = new Empregado("Beatriz", "Souza", 3200.0);

        System.out.println("--- Salario anual inicial ---");
        System.out.println(emp1.getPrimeiroNome() + " " + emp1.getSobrenome() + ": " + emp1.getSalarioAnual());
        System.out.println(emp2.getPrimeiroNome() + " " + emp2.getSobrenome() + ": " + emp2.getSalarioAnual());

        // Aumento de 10% no salario mensal
        emp1.setSalarioMensal(emp1.getSalarioMensal() * 1.10);
        emp2.setSalarioMensal(emp2.getSalarioMensal() * 1.10);

        System.out.println("\n--- Salario anual apos aumento de 10% ---");
        System.out.println(emp1.getPrimeiroNome() + " " + emp1.getSobrenome() + ": " + emp1.getSalarioAnual());
        System.out.println(emp2.getPrimeiroNome() + " " + emp2.getSobrenome() + ": " + emp2.getSalarioAnual());
    }
}
