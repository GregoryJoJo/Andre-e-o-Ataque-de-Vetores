import java.util.Scanner;

public class Missao14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Largura:");
        int largura = scanner.nextInt();
        System.out.println("Altura:");
        int altura = scanner.nextInt();
        
        for (int i = 0; i < altura; i++) 
        {
            for (int j = 0; j < largura; j++) {
                System.out.print("#");
            }
            System.out.println(); 
        }

        scanner.close();
    }
}