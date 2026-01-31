import java.util.Scanner;

public class Missao6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escolha seu Sensei (1-3):");
        int escolha = scanner.nextInt();
        
        switch (escolha) 
        {
            case 1: System.out.println("Time 7 (Kakashi)"); break;
            case 2: System.out.println("Time 8 (Kurenai)"); break;
            case 3: System.out.println("Time 10 (Asuma)"); break;
            default: System.out.println("Time desconhecido");
        }

        scanner.close();
    }
}