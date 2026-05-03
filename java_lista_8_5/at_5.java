package java_lista_8_5;

import java.util.Scanner;

public class at_5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double citA = 50000;
        double citB = 150000;
        double txFB = 0.015;
        int anos = 0;
        System.out.print("Digite a taxa de crescimento anual da Cidade A (em %): ");
        double txA = sc.nextDouble() / 100;
        System.out.println("Iniciando Simulação");
        while (citA < citB) {
            anos++;
            citA += citA * txA;
            citB += citB * txFB;
            double diferenca = Math.abs(citA - citB);

            if (diferenca < 10000 || anos % 5 == 0) {
                System.out.printf("Ano %d - Atenção: Cidades se aproximando em tamanho!%n", anos);
            }
            System.out.printf("Ano %d: Cidade A: %.0f | Cidade B: %.0f%n", anos, citA, citB);
        }
        System.out.println(" Resultado Final");
        System.out.printf("A cidade A ultrapassou a cidade B em %d anos.%n", anos);
        System.out.printf("População Final A: %.0f%n", citA);
        System.out.printf("População Final B: %.0f%n", citB);
        sc.close();
    }
}
