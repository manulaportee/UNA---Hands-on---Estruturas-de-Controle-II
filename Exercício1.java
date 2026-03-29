import java.util.Scanner;

public class Exercício1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        String respostaUsuario;
        
        System.out.println("Seja bem-vindo(a) ao exercício 1 do Hands On 2!");
        System.out.println("Você deseja ver uma surpresa preparada para esse exercício? (Digite 'sim' ou 'não')");
            respostaUsuario = scanner.nextLine();

        if (respostaUsuario.equals("sim")) {
            System.out.println("Aqui está a surpresa para você!\n  +\"\"\"\"\"+                                                 \r\n" + //
                                "[| o o |]                                                \r\n" + //
                                " |  ^  |                                                 \r\n" + //
                                " | '-' |                                                 \r\n" + //
                                " +-----+");
        } else {
            System.out.println("Tudo bem, até a próxima!");
        }
    }
    
}