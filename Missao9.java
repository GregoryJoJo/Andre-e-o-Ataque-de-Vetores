import java.util.Scanner;

public class Missao9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tigelas = 0;
        char op;
        
        do 
        {
            tigelas++;
            System.out.println("Quer mais uma tigela? (s/n)");
            op = scanner.next().charAt(0);
        } 
        while (op == 's');
        
        System.out.println("Total comido: " + tigelas + " tigelas");

        scanner.close();
    }
}