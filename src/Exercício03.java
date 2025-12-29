/// EXERCÍCIO 3
//  Escreva um código que receba a base e a altura de um retângulo, calcula sua área  e exiba na tela
// Fórmula: área = base * altura

import java.util.Scanner;

public class Exercício03 {
    public static void main(String[] args) {

        double base, altura, area;
        Scanner i = new Scanner(System.in);

        System.out.print("Tamanho da base: ");
        base = i.nextDouble();
        System.out.print("Altura: ");
        altura = i.nextDouble();

        System.out.println(area = base * altura);
    }
}
