/// EXERCÍCIO SWITCH CASE //////

import java.util.Scanner;

public class Exercicio06_SwitchCase {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        System.out.println("Olá, esse é o seu mural diário: \n1 = Domingo \n2 = Segunda \n3 = Terça \n4 = Quarta \n5 = Quinta \n6 = Sexta \n7 = Sábado" );
        System.out.println("Escolha um dia da semana e eu te digo uma mensagem");
        var option = scanner.nextInt(); // crie a variável
        switch (option) { // chame a variável dentro do switch
            case 1:
                System.out.println("Hoje é Domingo, já fez a macarronada?");
                break;
            case 2 :
                System.out.println("Hoje é segunda, beba água!!");
                break;
            case 3:
                System.out.println("Hoje é terça-feira. Escove os dentes.");
                break;
            case 4:
                System.out.println("Quarta, já chegamos no meio da semana, não deixe a preguiça te vencer.");
                break;
            case 5:
                System.out.println("Quinta - consegue sentir o leve cheiro do fim de semana?");
                break;
            case 6:
                System.out.println("Hoje é SEXTA-FEIRA, sextou?");
                break;
            case 7:
                System.out.println("SABADOOOOOUUUU!!!!");
                break;
            default:
                System.out.println("Mete o louco não, escolha um dia da semana! Vacilou, vai ter que rodar o sistema de novo!");
        }
    }
}
