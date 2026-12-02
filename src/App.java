public class App {
    public static void main(String[] args) throws Exception {
        int compra1 = 1000;
        int compra2 = 2000;
        int total = compra1 + compra2;
        if (total > 5000) {
            System.out.println("Você é cliente Ouro");
        } else if (total > 2000) {
            System.out.println("Você é cliente Prata");
        } else {
            System.out.println("Você é cliente Bronze");
        }
    }
}
