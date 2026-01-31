import java.util.Scanner;

public class Missao24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Rasengan:");
        String jutsu = scanner.nextLine();
        
        System.out.println(jutsu.toUpperCase()); 
        System.out.println("JUTSU ATIVADO!");

        scanner.close();
    }
}