import java.util.Scanner;

public class Exercicio14_Numero_Par_Impar {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("Informe um número");
        var numero = s.nextInt();
        while (true) {
            System.out.println("Informe o número para verificação");
            var verif = s.nextInt();
            if (verif < numero) {
                System.out.printf("Informe um número maior que %s \n", numero);
                continue;
            }
            var resultado = verif % numero;

            System.out.printf("%s X %s = %s \n", verif, numero, resultado);
            if (resultado != 0) break;
        }
    }
}
