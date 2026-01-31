import java.util.Scanner;

public class Missao12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) 
        { 
            System.out.println("Nome do inimigo:");
            String nome = scanner.nextLine();
            
            if (nome.equals("Orochimaru")) {
                System.out.println("Fugir!");
                break; 
            }
        }

        scanner.close();
    }
}