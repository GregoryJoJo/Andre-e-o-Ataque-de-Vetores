import java.util.Scanner;

public class Missao4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nível de Chakra (0 a 100):");
        int chakra = scanner.nextInt();
        
        if (chakra >= 90) 
            {System.out.println("Kage");} 
        else if (chakra >= 70) 
            {System.out.println("Jounin");} 
        else if (chakra >= 50) 
            {System.out.println("Chunin");} 
        else 
            {System.out.println("Genin");}

        scanner.close();
    }
}