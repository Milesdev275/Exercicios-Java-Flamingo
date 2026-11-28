package arrays;

/** Contar positivos, negativos e zeros em uma matriz. */
public class Exercicio43 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        int positivos = 0;
        int negativos = 0;
        int zeros = 0;
        for (int[] linha : matriz) {
            for (int valor : linha) {
                if (valor > 0) {
                    positivos++;
                } else if (valor < 0) {
                    negativos++;
                } else {
                    zeros++;
                }
            }
        }
        System.out.printf("Positivos: %d | Negativos: %d | Zeros: %d%n", positivos, negativos, zeros);
    }
}
