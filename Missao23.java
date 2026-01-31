import java.util.Scanner;

public class Missao23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Naruto e Sasuke são um casal:");
        String frase = scanner.nextLine();
        System.out.println("Número de caracteres: " + frase.length());

        scanner.close();
    }
}