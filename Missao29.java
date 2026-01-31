import java.util.Scanner;

public class Missao29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a palavra:");
        String palavra = scanner.nextLine();
        
        String invertida = new StringBuilder(palavra).reverse().toString();
        
        if (palavra.equalsIgnoreCase(invertida)) 
            {System.out.println("É um palíndromo!");} 
        else 
            {System.out.println("Não é um palíndromo.");}

        scanner.close();
    }
}