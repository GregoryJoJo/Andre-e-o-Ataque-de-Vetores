import java.util.Scanner;

public class Missao8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número de flexões:");
        int n = scanner.nextInt();
        
        int count = 1;
        while (count <= n) 
            {System.out.println("Flexão " + count);count++;}

        scanner.close();
    }
}