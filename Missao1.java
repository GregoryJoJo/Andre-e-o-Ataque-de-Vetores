import java.util.Scanner; 

public class Missao1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Nome do Ninja:");
        String nome = scanner.nextLine();
        
        System.out.println("Idade:");
        int idade = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.println("Missão Favorita:");
        String missao = scanner.nextLine();
        
        System.out.println("O ninja " + nome + ", de " + idade + " anos, deseja completar a missão " + missao);

        scanner.close();
    }
}