public class Aula13_exercicio03 {
    public static void main(String[] args) throws Exception {
      int lote = 0;
        for (int i = 1; i < 51; i++) {
        System.out.println("NOTEBOOK-00" + (i));
        if (i % 10 == 0) {
            System.out.printf("Lote %d concluido\n", ++lote);
        }
    }System.out.printf("Total de itens processados: %d\n", 50);
    }
}