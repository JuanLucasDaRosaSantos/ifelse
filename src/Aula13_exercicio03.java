public class Aula13_exercicio03 {
    public static void main(String[] args) throws Exception {
     //refazer este código utilizando do while
        int lote = 0;
        int i = 1;
        do {
            System.out.println("NOTEBOOK-00" + (i));
            if (i % 10 == 0) {
                System.out.printf("Lote %d concluido\n", ++lote);
            }
            i++;
        } while (i < 51);
        System.out.printf("Total de itens processados: %d\n", 50);
    }
}