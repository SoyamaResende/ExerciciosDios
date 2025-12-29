import java.util.Scanner;

public class Exercicio13_Par_Impar {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int n1, n2;
        String opcao;

        System.out.println("Um número");
        n1 = s.nextInt();

        do {
            System.out.println("Segundo número");
            n2 = s.nextInt();
            if (n2 <= n1) {
                System.out.println("O segundo número deve ser maior.");
            }
        } while (n2 <= n1) ;

        System.out.println("Escolha:  PAR ou IMPAR");
        opcao = s.next();

        System.out.printf("Intervalo de %s até %s \n", n2, n1);

        for (int i = n2; i >= n1; i--) {
            if (opcao.equalsIgnoreCase("par") && i % 2 == 0) {
                System.out.println(i);
            }
            if (opcao.equalsIgnoreCase("impar") && i % 2 != 0) {
                System.out.println(i);
            }
        }
        s.close(); // aprendendo sobre boas práticas
    }
}
