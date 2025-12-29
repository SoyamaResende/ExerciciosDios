//  2º Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu IMC (imc = peso / (altura*altura)) e seja exibida a mensagem de acordo com o resultado:
//        - Se for menor ou igual a 18,5 "Abaixo do peso" ;

import java.util.Scanner;

public class Exercicio12_Imc {
    public static void main(String[] args) {

        /// ///////////EXERCÍCIO 2º /////
        Scanner s = new Scanner(System.in);
        double altura = 0, peso = 0, imc;

        System.out.print("Digite sua altura: ");
        altura = s.nextDouble();
        System.out.print("Digite seu peso: ");
        peso = s.nextDouble();
        imc = peso/(altura*altura);
        if ( imc <= 18.5) {
            System.out.println("Abaixo do peso");
        }
        if (imc >= 18.6 && imc <= 24.9) {
            System.out.println("Peso Ideal, parabéns!");
        }
        if (imc >= 25.0 && imc <= 29.9) {
            System.out.println("Levemente acima do peso");
        }
        if (imc >= 30.0 && imc <= 34.9) {
            System.out.println("Obesidade Grau I, vá ao médico");

        }
        if (imc >= 35.0 && imc <= 39.0) {
            System.out.println("Obesidade grau II (severa");

        }
        if (imc >= 40) {
            System.out.println("Obesidade III (Mórbida)");

        }
    }
}
