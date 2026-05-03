package java_lista_8_5;

import java.util.Scanner;

public class at_4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor digite o consumo do mês.");
        System.out.println("Ou digite 0 para sair");
        while (true){
            double cons= sc.nextDouble();
            if (cons==0){
                System.out.println("operaçao encerrado ");
                break;
            }
            else if (cons<=15){
                System.out.println("sua conta ficou no valor de R$35,00");
            } else if (cons>15&&cons<=30) {
                double resultado=((cons-15)*4.50)+35;
                System.out.printf ("o valor da sua conta ficou:R$ %.2f",resultado);
            } else if (cons>30) {
                double resultado2=((cons-30)*7.00)+35;
                System.out.printf ("o valor da sua conta ficou:R$ %.2f",resultado2);
            }
        }sc.close();
    }
}
