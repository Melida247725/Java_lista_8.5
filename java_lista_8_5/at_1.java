package java_lista_8_5;

import java.util.Scanner;

public class at_1 {    static void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("digite um numero positivo ou digite 1 para sair");
    int num,cont=0,soma=0,soma1=0;
    do {
        num=sc.nextInt();
        if (num%2==0){
            soma=num/2;
            cont++;
            System.out.println("resultado do numero par: " +soma);
        }else if (num!=1&&num%2!=0) {
            soma1 = (num * 3) + 1;
            cont++;
            System.out.println("resultado do impar : " + soma1);
        }
    }while (num!=1);
    System.out.println("A quantidade de calculos necessarios foram: " +cont);
    sc.close();
}

}
