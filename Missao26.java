import java.util.Scanner;

public class Missao26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a frase:");
        String frase = scanner.nextLine();
        
        if (frase.contains("Akatsuki")) 
            {System.out.println("PERIGO DETECTADO");} 
        else 
            {System.out.println("Área segura");}

        scanner.close();
    }
}