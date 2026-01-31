import java.util.Scanner;

public class Missao7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a senha:");
        String senha = scanner.nextLine();
        
        if (senha.equals("SapoGama")) 
            {System.out.println("Acesso ao Monte Myoboku");} 
        else 
            {System.out.println("Acesso Negado");}

        scanner.close();
    }
}