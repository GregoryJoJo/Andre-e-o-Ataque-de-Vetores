public class Missao17 {
    public static void main(String[] args) {
        int[] chakra = {80, 50, 95, 20, 100}; 
        int maior = chakra[0];
        
        for (int i = 0; i < chakra.length; i++) 
        {
            if (chakra[i] > maior) {
                maior = chakra[i];
            }
        }
        System.out.println("Chakra Máximo: " + maior);
    }
}
