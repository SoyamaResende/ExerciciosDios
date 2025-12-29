import java.util.Scanner;

public class Exercicio11_Tabuada {
    public static void main(String[] args) {

        //EXERCÍCIOS ////
        //  1º Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
        Scanner s = new Scanner(System.in);
        int num, resu, i;

        System.out.println("-------- Tabuada -----");
        System.out.print("Por favor, digite um número: ");
        num = s.nextInt();
        System.out.printf("Tabuada do número %s. \n", num );
        for (i = 1; i <=10; i++) {
            resu = num * i;
            System.out.printf(" %s X %s = %s \n", num, i, resu);
        }

    }
    }

