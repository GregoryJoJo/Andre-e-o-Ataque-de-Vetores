import java.util.Scanner;

public class Missao11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int somaChakra = 0;
        
        for (int i = 1; i <= 5; i++) 
        {
            System.out.println("Digite o chakra do ninja " + i + ":");
            int valor = scanner.nextInt();
            somaChakra += valor;
        }
        System.out.println("Total de Chakra acumulado: " + somaChakra);

        scanner.close();
    }
}