package br.com.poo;

import javax.swing.JOptionPane;
import br.com.poo.modelo.Contador;

public class TesteContador {
    public static void main(String[] args) {
        Contador contador = new Contador();

        String input = JOptionPane.showInputDialog("Quantas vezes desejas incrementar o contador?");
        if (input != null && !input.trim().isEmpty()) {
            int vezes = Integer.parseInt(input.trim());
            for (int i = 0; i < vezes; i++) {
                contador.incrementar();
            }
        }

        JOptionPane.showMessageDialog(null, "Valor apos incrementos: " + contador.getValor());

        contador.zerar();
        JOptionPane.showMessageDialog(null, "Valor apos zerar: " + contador.getValor());
    }
}
