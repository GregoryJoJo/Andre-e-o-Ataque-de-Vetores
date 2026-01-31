public class Missao20 {
    public static void main(String[] args) {
        char[][] mapa = new char[3][3];
        
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) {
                mapa[i][j] = '-';
            }
        }
        
        mapa[1][1] = 'X'; 
        mapa[0][2] = 'O'; 
        
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) {
                System.out.print(mapa[i][j] + " ");
            }
            System.out.println();
        }
    }
}