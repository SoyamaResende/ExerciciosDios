/////// EXERCÍCIO 2: Escreva um código que receba o tamanho do lado de um quadrado, calcule a área e exiba na tela
///  Fórmula: área = lado * lado ///

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        double lado, area;

        Scanner n = new Scanner(System.in);

        System.out.println("Olá, seja bem-vindo(a)");
        System.out.println(" -------------------- ");
        System.out.println("Por favor digite o tamando do lado do seu quadrado");
        lado = n.nextDouble();
        System.out.println(area = lado * lado);
    }
}
