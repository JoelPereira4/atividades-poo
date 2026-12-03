//att da aula 1
import java.util.Scanner;

public class Intervalo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        
        System.out.print("Digite o limite inferior: ");
        int inferior = entrada.nextInt();

        System.out.print("Digite o limite superior: ");
        int superior = entrada.nextInt();

        if (inferior > superior) {
            System.out.println("Erro: o limite inferior nao pode ser maior que o limite superior.");
            entrada.close();
            return;
        }

        int soma = 0;
        int quantidade = 0;
        int impares = 0;

        for (int i = inferior; i <= superior; i++) {
            soma += i;
            quantidade++;

            if (i % 2 != 0) {
                impares++;
                System.out.println(i + " -> impar");
            } else {
                System.out.println(i + " -> par");
            }
        }

        System.out.println("\nSoma dos inteiros: " + soma);
        System.out.println("Quantidade de inteiros: " + quantidade);
        System.out.println("Quantidade de impares: " + impares);

        entrada.close();
    }
}
