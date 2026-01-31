public class Missao28 {
    public static void main(String[] args) {
        String texto = "Naruto-Sasuke-Sakura";
        String[] equipe = texto.split("-"); 
        
        for (String ninja : equipe) 
            {System.out.println(ninja);}
    }
}