public class Aula14_exercicio03 {
 public static void main (String[] args) {
 int[] pedidoValor = {450, 1200, 850, 2000, 650, 1500};
    for (int i = 0; i < pedidoValor.length; i++) {
        if (pedidoValor[i] > 1000) {
            System.out.println("Pedido " + (i + 1) + ": Valor acima de R$1000,00 - Valor: R$" + pedidoValor[i]);
            } 
        }
    }
}