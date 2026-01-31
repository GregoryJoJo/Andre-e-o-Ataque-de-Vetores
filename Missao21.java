public class Missao21 {
    public static void main(String[] args) {
        int[][] territorio = {{5, 10}, {2, 3}}; 
        int soma = 0;
        
        for (int i = 0; i < 2; i++) 
        {
            for (int j = 0; j < 2; j++) {
                soma += territorio[i][j];
            }
        }
        System.out.println("Soma do território: " + soma);
    }
}