public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Introduce la altura de la piramide: "));
        int base = altura - 2;
        for (int i = 1; i <= altura; i++) {
            if (i == altura)
                System.out.print(" ");
            else
                System.out.print("*");
            for (int j = 0; j < base; j++) {
                    System.out.print(" ");
            }
            if (i != altura) {
                System.out.println("*");
            }
        }
    }
}
