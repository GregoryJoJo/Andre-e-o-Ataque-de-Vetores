import java.util.Scanner;
import java.util.ArrayList; 

public class Missao30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> listaDeMissoes = new ArrayList<>(); 
        int opcao;
        
        do {
            System.out.println("-GERENCIADOR DE MISSÕES-");
            System.out.println("1.Cadastrar Missão");
            System.out.println("2.Listar Missões");
            System.out.println("3.Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome da missão:");
                    String novaMissao = scanner.nextLine();
                    listaDeMissoes.add(novaMissao); 
                    System.out.println("Missão adicionada com sucesso!");
                    break;
                    
                case 2:
                    System.out.println("-Missões Cadastradas-");
                    for (String missao : listaDeMissoes) {
                        System.out.println("- " + missao);
                    }
                    break;
                    
                case 3:
                    System.out.println("Saindo do sistema...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (opcao != 3); 

        scanner.close();
    }
}