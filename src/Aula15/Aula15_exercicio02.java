public class Aula15_exercicio02 {
    public static void main(String[] args) {
        exibirDeposito();
    }

    public static void exibirDeposito() {
        String[][] estoque = {
            {"O", "L", "O", "L"},
            {"L", "O", "L", "O"},
            {"O", "L", "O", "L"},
            {"L", "O", "L", "O"}
        };

        for (String[] linha : estoque) {
            for (String produto : linha) {
                System.out.print(produto);
            }
            System.out.println();
        }
    }
}
