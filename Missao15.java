import java.util.Scanner;

public class Missao15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] bolsa = new String[3]; 
        
        for (int i = 0; i < bolsa.length; i++) 
        {
            System.out.println("Digite o nome de 3 ferramentas ninja" + (i+1) + ":");
            bolsa[i] = scanner.nextLine();
        }
        System.out.println("Ferramentas guardadas!");

        scanner.close();
    }
}