public class Aula13_exercicio02 {
    public static void main(String[] args) throws Exception {
for (int i = 1; i < 26; i++) {
            System.out.println("MONITOR-00" + (i));
        if (i % 5 == 0) { 
            System.out.println("Lote concluido");
        }
        } 
    }
}