import java.util.Scanner;

public class Missao27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nome completo:");
        String nome = scanner.nextLine();
        
        if (nome.length() > 0) 
            {System.out.println("Primeira letra: " + nome.charAt(0));}

        scanner.close();
    }
}