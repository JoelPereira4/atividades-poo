public class TesteInvoice {
    public static void main(String[] args) {
        Invoice fatura1 = new Invoice("001", "Teclado mecanico", 2, 250.0);
        System.out.println("Fatura 1 - Item: " + fatura1.getNumeroItem()
                + " (" + fatura1.getDescricao() + ")"
                + " | Qtd: " + fatura1.getQuantidade()
                + " | Preco unitario: " + fatura1.getPrecoUnitario()
                + " | Total: " + fatura1.getInvoiceAmount());

        // Testando valores negativos/zerados para validar a regra do enunciado
        Invoice fatura2 = new Invoice("002", "Mouse sem fio", -3, -45.5);
        System.out.println("Fatura 2 - Item: " + fatura2.getNumeroItem()
                + " (" + fatura2.getDescricao() + ")"
                + " | Qtd: " + fatura2.getQuantidade()
                + " | Preco unitario: " + fatura2.getPrecoUnitario()
                + " | Total: " + fatura2.getInvoiceAmount());
    }
}

