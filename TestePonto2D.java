package br.com.poo;

import javax.swing.JOptionPane;
import br.com.poo.modelo.Ponto2D;

public class TestePonto2D {
    public static void main(String[] args) {
        Ponto2D p1 = new Ponto2D();

        double x2 = Double.parseDouble(JOptionPane.showInputDialog("Digite a coordenada X do ponto 2:"));
        double y2 = Double.parseDouble(JOptionPane.showInputDialog("Digite a coordenada Y do ponto 2:"));
        Ponto2D p2 = new Ponto2D(x2, y2);

        Ponto2D p3 = new Ponto2D(p2);
        Ponto2D cloneP2 = p2.clonar();

        double dist = p1.distancia(p2);
        boolean saoIguais = p2.equals(cloneP2);

        String resumo = "Ponto 1 (origem): " + p1
                + "\nPonto 2: " + p2
                + "\nPonto 3 (copia): " + p3
                + "\nClone do Ponto 2: " + cloneP2
                + "\nDistancia entre Ponto 1 e Ponto 2: " + String.format("%.2f", dist)
                + "\nPonto 2 equals Clone? " + saoIguais;

        JOptionPane.showMessageDialog(null, resumo);

        p1.mover(2.0, 3.0);
        JOptionPane.showMessageDialog(null, "Ponto 1 apos mover para (2.0, 3.0): " + p1);
    }
}
