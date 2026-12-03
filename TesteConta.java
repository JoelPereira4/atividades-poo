import javax.swing.JOptionPane;

public class TesteConta {
    public static void main(String[] args) {
        String titular = JOptionPane.showInputDialog("Digite o nome do titular:");
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o numero da conta:"));
        String agencia = JOptionPane.showInputDialog("Digite a agencia:");
        double saldoInicial = Double.parseDouble(JOptionPane.showInputDialog("Digite o saldo inicial:"));

        int dia = Integer.parseInt(JOptionPane.showInputDialog("Data de abertura - Digite o dia:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Data de abertura - Digite o mes:"));
        int ano = Integer.parseInt(JOptionPane.showInputDialog("Data de abertura - Digite o ano:"));

        Data abertura = new Data(dia, mes, ano);
        Conta conta = new Conta(titular, numero, agencia, saldoInicial, abertura);

        double valorDeposito = Double.parseDouble(JOptionPane.showInputDialog("Digite um valor para depositar:"));
        conta.depositar(valorDeposito);

        double valorSaque = Double.parseDouble(JOptionPane.showInputDialog("Digite um valor para sacar:"));
        conta.sacar(valorSaque);

        JOptionPane.showMessageDialog(null, conta.recuperaDadosParaImpressao());
    }
}

