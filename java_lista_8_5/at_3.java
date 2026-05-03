package java_lista_8_5;

import java.util.Arrays;
import java.util.Scanner;

public class at_3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Digite a primeira nota ou um valor negativo para sair. ");
            double nt1 = sc.nextDouble();
            if (nt1 < 0) {
                System.out.println("Programa encerrado.");
                break;
            }
            System.out.print("Digite a segunda nota: ");
            double nt2 = sc.nextDouble();
            System.out.print("Digite a terceira nota: ");
            double nt3 = sc.nextDouble();
            double[] notas = {nt1, nt2, nt3};
            Arrays.sort(notas);
            double menor = notas[0];
            double meio = notas[1];
            double maior = notas[2];
            double media = ((maior * 5) + (meio * 3 )+ (menor * 2)) / 10;
            if (media >= 7 && media > 4) {
                System.out.println("Resultado: Aprovado Especial");
            } else {
                System.out.println("Resultado: Não se qualificou");
            }
        }
        sc.close();
    }
}
