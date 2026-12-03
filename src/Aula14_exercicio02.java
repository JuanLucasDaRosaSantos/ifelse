public class Aula14_exercicio02 {
    public static void main (String[] args) {
        int[] estoque = {10, 5, 8, 12, 0};
        String[] produtos = {"Mouse Gamer", "Teclado Mecanico", "Headset RGB", "Webcam Full HD", "Monitor Gamer"};
        for (int i = 0; i < produtos.length && i < estoque.length; i++) {
             if (estoque[i] > 0) {
                System.out.println("Produto: " + produtos[i] + " - Estoque: " + estoque[i]);
             } 
            
        }
    }
}
