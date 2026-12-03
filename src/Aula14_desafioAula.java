public class Aula14_desafioAula {
    public static void main(String[] args) {
    /*  gerar array de estoque de produtos e nomes que imprima assim:
        RODUTO: MOUSE
ESTOQUE: 15
STATUS: ESTOQUE NORMAL
PRODUTO: TECLADO
ESTOQUE: 0
STATUS: SEM ESTOQUE
PRODUTO: HEADSET
ESTOQUE: 4
STATUS: REPOSIÇÃO URGENTE

    */
   int[] estoque = {15, 0, 4};
   String[] produtos = {"Mouse", "Teclado", "Headset"};
   for (int i = 0; i < produtos.length && i < estoque.length; i++) {
        System.out.println("PRODUTO: " + produtos[i]);
        System.out.println("ESTOQUE: " + estoque[i]);
        if (estoque[i] == 0) {
            System.out.println("STATUS: SEM ESTOQUE");
        } else if (estoque[i] <= 5) {
            System.out.println("STATUS: REPOSIÇÃO URGENTE");
        } else if (estoque[i] <= 9) {
            System.out.println("STATUS: ESTOQUE CRÍTICO");
        } else {
            System.out.println("STATUS: ESTOQUE NORMAL");
        }
    }

    }
}
