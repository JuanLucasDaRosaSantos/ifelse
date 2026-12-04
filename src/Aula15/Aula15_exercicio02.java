package Aula15;

public class Aula15_exercicio02 {
    public static void main(String[] args) {
        exibirDeposito();
    }

    public static void exibirDeposito() {
        String[][] estoque = {
            {"O", "L", "O", "L", "O"},
            {"L", "O", "L", "O", "O"},
            {"O", "L", "O", "L", "L"}
        };

        for (String[] linha : estoque) {
            for (String produto : linha) {
                System.out.print(produto);
            }
            System.out.println();
        }
    }
}
