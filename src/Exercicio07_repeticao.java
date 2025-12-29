// EXERCÍCIOS DE REPETIÇÃO ////

import java.util.Scanner;

public class Exercicio07_repeticao {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        for (;;) {
            System.out.println("Digite um nome: ");
            var nome = scanner.next();
            System.out.println(nome);

            if (nome.equalsIgnoreCase("sair") || nome.equalsIgnoreCase("pare")) {
                System.out.println("Fim do programa");
                break;
            }

        }
    }
}
