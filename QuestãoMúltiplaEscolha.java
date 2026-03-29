import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

public class QuestãoMúltiplaEscolha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String opção;
        int tentativa = 0;
        boolean acertou = false;

        do {
            tentativa++;

        System.out.println("Qual dessas explicações melhore se refere à Lei de Fitts");
        System.out.println("a) Lei que contém os limites que delimitam até onde o cursor do mouse pode chegar na tela.");
        System.out.println("b) Lei que traz como ideia principal a implementação da programação primeiramente em dispositivos mobiles e, somente após inserido nesse sistema, implementa-se em outros dispositivos.");
        System.out.println("c) Lei que traz o conceito geral da compilação de código ser necessária para não somente um sistema operacional.");
        System.out.println("d) Lei que afirma que o tempo para alcançar um alvo depende da distância até ele e do seu tamanho.");
        System.out.println("e) Lei que demonstra a importância dos programas serem feitos em portugol.");
        System.out.print("Digite a opção (a, b, c, d, e): ");
        opção = scanner.nextLine();

         switch (opção.toLowerCase()) {
                case "d":
                    System.out.println("Resposta correta!");
                    System.out.println("Você acertou na tentativa " + tentativa);
                    acertou = true;
                    break;

                case "a":
                case "b":
                case "c":
                case "e":
                    System.out.println("Resposta incorreta.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (!acertou && tentativa < 3);

        if (!acertou) {
            System.out.println("\nResposta incorreta nas 3 tentativas.");
        }

        scanner.close();
    }
}
