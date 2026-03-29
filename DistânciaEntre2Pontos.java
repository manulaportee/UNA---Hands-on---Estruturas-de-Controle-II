import java.util.Scanner;

public class DistânciaEntre2Pontos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a coordenada do primeiro ponto (x1): ");
        double x1 = scanner.nextDouble();
        System.out.println("Digite a coordenada do primeiro ponto (y1): ");
        double y1 = scanner.nextDouble();
        System.out.println("Digite a coordenada do segundo ponto (x2): ");
        double x2 = scanner.nextDouble();
        System.out.println("Digite a coordenada do segundo ponto (y2): ");
        double y2 = scanner.nextDouble();

        double distancia = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        System.out.println("A distância entre os dois pontos é: " + distancia);

        scanner.close();
    }
}
