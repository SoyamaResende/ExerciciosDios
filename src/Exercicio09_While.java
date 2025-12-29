/// EXERCÍCIOS DE WHILE (ENQUANTO) /////

import java.util.Scanner;

public class Exercicio09_While {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        var nome = "";
        while (true) {
            System.out.println("Informe um nome");
            nome = scanner.next();
            System.out.println(nome);

            if (nome.equalsIgnoreCase("sair")) break;
        }

    }
}
