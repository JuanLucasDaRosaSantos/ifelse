public class Aula15_exercicio03 {
    public static void main(String[] args) {
        Aula15_exercicio02 A15E02 = new Aula15_exercicio02();
        A15E02.exibirDeposito();
        System.out.println(contarLivres());
    
    } public static int contarLivres(int[] args) {
        int count = 0;
        for (int i = 0; i < args.length; i++) {
            if (args[i] == 0) {
                count++;
            }
        }
        return count;
    }

}
