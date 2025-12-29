import java.util.Scanner;

public class Exercicio05_if_else {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        System.out.println("Informe seu nome:");
        var nome = scanner.next();
        System.out.println("Informe sua idade");
        var idade = scanner.nextInt();
        System.out.println("Você tem inseção? (s/N)");
        var insento = scanner.next().equalsIgnoreCase("s"); // aqui é pra ignorar se é letra maiúscula ou minúscula.

        if (idade >= 18) {
            System.out.printf("%s tem %s anos, você pode dirigir \n", nome, idade);
        }else if (idade >= 16 && insento) {
            System.out.printf("%s apesar de você ter %n anos, você está insento e pode dirigir \n", nome, idade);
        } else {
            System.out.printf("%s, você não tem idade ainda para dirigir \n", nome);
        }
    }
}
