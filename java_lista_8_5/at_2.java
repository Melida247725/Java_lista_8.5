package java_lista_8_5;

public class at_2 {
    static void main() {
        int num = 0;
        int num2 = 1;
        int num3;
        int soma1 = 0;
        do {
            num3 = num + num2;
            num = num2;
            num2 = num3;
            if (num3 % 2 != 0 && num3 % 3 == 0) {
                soma1 = num3 + soma1;
            }

        } while (num3 < 50000);
        System.out.println("A soma final e " + soma1);
    }
}
