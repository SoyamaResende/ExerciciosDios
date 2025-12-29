/// Exercício 04:   Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas ///

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {

        Scanner b = new Scanner(System.in);

        String p1, p2;
        int i1,i2, dif;
        System.out.print("Nome da primeira pessoa: ");
        p1 = b.next();
        System.out.print("Informe a idade dela");
        i1 = b.nextInt();
        System.out.println("Agora digite o nome da segunda pessoa");
        p2 = b.next();
        System.out.println("digite a idade dela");
        i2 = b.nextInt();

        System.out.println(dif = Math.abs(i1 - i2) );
    }
}
