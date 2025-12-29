///// EXERCÍCIO 1: /Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá, 'Fulano' você tem 'X' anos" //////

import java.time.OffsetDateTime;
import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int anoBase = OffsetDateTime.now().getYear(), ano;
        String nome;

        System.out.println("Digite seu nome: ");
        nome = s.nextLine();
        System.out.println("Digite o ano do seu nascimento");
        ano = s.nextInt();
        int idade =  anoBase - ano;
        System.out.printf("Olá %s você tem %s anos \n", nome, idade );
    }
}
