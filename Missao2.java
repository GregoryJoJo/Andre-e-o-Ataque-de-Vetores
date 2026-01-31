import java.util.Scanner;

public class Missao2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantas bandanas deseja comprar?");
        int qtd = scanner.nextInt();
        double total = qtd * 45.50;
        System.out.println("Total a pagar: " + total + " Ryos");

        scanner.close();
    }
}