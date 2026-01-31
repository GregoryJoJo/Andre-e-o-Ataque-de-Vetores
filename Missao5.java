import java.util.Scanner;

public class Missao5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Possui convite? (true/false)");
        boolean temConvite = scanner.nextBoolean();
        System.out.println("É da aldeia da folha? (true/false)");
        boolean ehDaAldeia = scanner.nextBoolean();
        
        if (temConvite && ehDaAldeia) 
            {System.out.println("Entrada Liberada");} 
        else 
            {System.out.println("Entrada Negada");}

        scanner.close();
    }
}